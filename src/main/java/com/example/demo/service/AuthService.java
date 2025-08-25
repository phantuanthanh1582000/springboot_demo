package com.example.demo.service;

import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.StringJoiner;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.example.demo.dto.req.IntrospectRequest;
import com.example.demo.dto.req.LoginRequest;
import com.example.demo.dto.req.LogoutRequest;
import com.example.demo.dto.res.IntrospectResponse;
import com.example.demo.dto.res.LoginResponse;
import com.example.demo.entity.InvalidatedToken;
import com.example.demo.entity.User;
import com.example.demo.exception.ErrorCode;
import com.example.demo.exception.MyAppException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.InvalidatedTokenRepository;
import com.example.demo.repository.UserRepository;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthService {

    UserRepository userRepository;
    InvalidatedTokenRepository invalidatedTokenRepository;
    UserMapper userMapper;

    @NonFinal
    @Value("${jwt.signerKey}")
    protected String SIGN_KEY;

    private String buildScope(User user){
        StringJoiner stringJoiner = new StringJoiner(" ");
        if(!CollectionUtils.isEmpty(user.getRoles())){
            user.getRoles().forEach(role -> {
                stringJoiner.add("ROLE_" + role.getName());
                if(!CollectionUtils.isEmpty(role.getPermissions())){
                    role.getPermissions().forEach(p -> stringJoiner.add(p.getName()));
                }
            });
        }
        return stringJoiner.toString();
    }

    private String generateToken(String username){
        User user = userRepository.findByUsername(username);
        JWSHeader jwsHeader = new JWSHeader(JWSAlgorithm.HS512);

        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
            .subject(username)
            .issuer("asilkyun.com")
            .issueTime(new Date())
            .expirationTime(new Date(Instant.now().plus(1,ChronoUnit.HOURS).toEpochMilli()))
            .claim("id", user.getId())
            .jwtID(UUID.randomUUID().toString())
            .claim("scope", buildScope(user))
            .build();

        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(jwsHeader, payload);

        try {
            jwsObject.sign(new MACSigner(SIGN_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            throw new RuntimeException("JWT signing failed", e);
        }
    }

    public IntrospectResponse introSpect(IntrospectRequest req) throws ParseException, JOSEException {
        boolean isValid = true;
        try {
            verifyToken(req.getToken());
        } catch (MyAppException e) {
            isValid = false; 
        }
        return IntrospectResponse.builder().valid(isValid).build();
    }

    private SignedJWT verifyToken(String token) throws ParseException, JOSEException {
       
        SignedJWT signedJWT = SignedJWT.parse(token);
        JWSVerifier verifier = new MACVerifier(SIGN_KEY.getBytes());

        if (!signedJWT.verify(verifier)) {
            throw new MyAppException(ErrorCode.TOKEN_INVALID);
        }

        Date expirationTime = signedJWT.getJWTClaimsSet().getExpirationTime();
        if (expirationTime == null || expirationTime.before(new Date())) {
            throw new MyAppException(ErrorCode.TOKEN_EXPIRED);
        }

        String jti = signedJWT.getJWTClaimsSet().getJWTID();
        if (jti != null && invalidatedTokenRepository.existsById(jti)) {
            throw new MyAppException(ErrorCode.TOKEN_INVALID);
        }

        return signedJWT;
    }

    public LoginResponse login(LoginRequest req){
        User user = userRepository.findByUsername(req.getUsername());
        if(user == null){
            throw new MyAppException(ErrorCode.NOT_FOUND);
        }

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        if(!passwordEncoder.matches(req.getPassword(), user.getPassword())){
            throw new MyAppException(ErrorCode.WRONG_PASSWORD);
        }

        String token = generateToken(req.getUsername());

        return LoginResponse.builder()
                .accessToken(token)
                .userResponse(userMapper.tUserResponse(user))
                .build();
    }

    public void logout(LogoutRequest req) throws ParseException, JOSEException {
        SignedJWT signedToken = verifyToken(req.getToken());
        String jti = signedToken.getJWTClaimsSet().getJWTID();
        Date expiryTime = signedToken.getJWTClaimsSet().getExpirationTime();

        if (jti != null) {
            InvalidatedToken invalidatedToken = InvalidatedToken.builder()
                    .id(jti)
                    .expiryTime(expiryTime)
                    .build();
            invalidatedTokenRepository.save(invalidatedToken);
        }
    }
}
