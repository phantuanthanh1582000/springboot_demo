package com.example.demo.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import com.example.demo.dto.req.UserCreateRequest;
import com.example.demo.dto.req.UserUpdateRequest;
import com.example.demo.dto.res.UserResponse;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.exception.ErrorCode;
import com.example.demo.exception.MyAppException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;



@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class UserService {
    
    UserRepository userRepository;
    RoleRepository roleRepository;
    PasswordEncoder passwordEncoder;
    UserMapper userMapper;

    public UserResponse createUser (UserCreateRequest req){

        if(userRepository.existsByUsername(req.getUsername())){
            throw new MyAppException(ErrorCode.EXISTED);
        }

        User user = userMapper.toUser(req); 

        user.setPassword(passwordEncoder.encode(req.getPassword()));

        Role role = roleRepository.findById("USER").orElseThrow(()->new MyAppException(ErrorCode.NOT_FOUND));
        user.setRoles(Set.of(role));

        userRepository.save(user);
        UserResponse userResponse = userMapper.tUserResponse(user);

        return userResponse;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getAllUsers(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); 
        log.info("Current user: {}", username);
        
        authentication.getAuthorities().forEach(g->log.info(g.getAuthority()));
    
        
        return userMapper.tList(userRepository.findAll());
    }

    @PostAuthorize("returnObject.username == authentication.name")
    public UserResponse getUserById(String id){
        return userMapper.tUserResponse(userRepository.findById(id).orElseThrow(() -> new MyAppException(ErrorCode.NOT_FOUND)));
    }

    private String getAuthen(){
        var authen = SecurityContextHolder.getContext().getAuthentication();
        
        JwtAuthenticationToken jwtAuthenticationToken = (JwtAuthenticationToken) authen;
        Jwt jwt = jwtAuthenticationToken.getToken();
        String id = jwt.getClaim("id");
        return id;
    }

    public UserResponse getMyInfo(){
        String id = getAuthen();
        return userMapper.tUserResponse(userRepository.findById(id).orElseThrow(() -> new MyAppException(ErrorCode.NOT_FOUND)));
    }

    public UserResponse updateUser(UserUpdateRequest req){
        String userId = getAuthen();

        User user = userRepository.findById(userId).orElseThrow(()->new MyAppException(ErrorCode.NOT_FOUND));
        userMapper.updateUser(req, user);
        
        if (req.getPassword() != null && !req.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(req.getPassword()));
        }

        if(req.getRoles() != null && !req.getRoles().isEmpty()){
            var roleString = req.getRoles();
            List<Role> list = roleRepository.findAllById(roleString);
            user.setRoles(new HashSet<>(list));
        }
        
        userRepository.save(user);
        return userMapper.tUserResponse(user);
    }

    public void deleteUser(String id) {
        userRepository.findById(id)
            .orElseThrow(() -> new MyAppException(ErrorCode.NOT_FOUND));
        userRepository.deleteById(id);
    }

}
