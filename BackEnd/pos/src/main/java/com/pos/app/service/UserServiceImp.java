package com.pos.app.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pos.app.dto.UserRequest;
import com.pos.app.dto.UserResponse;
import com.pos.app.model.User;
import com.pos.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements Userservice {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public  UserResponse createUser(UserRequest request){
       
        User newUser = convertToEntity(request);
       newUser =  userRepository.save(newUser);
       return convertToResponse(newUser);
        
     }

     private User convertToEntity(UserRequest request){

         return User.builder()
         .userId(UUID.randomUUID().toString())
         .email(request.getEmail())
         .password(request.getPassword())
         .role(request.getRole().toUpperCase())
         .name(request.getName())
         .build();
     }

     private UserResponse convertToResponse(User newUser){
        
       return  UserResponse.builder()
        .name(newUser.getName())
        .email(newUser.getEmail())
        .userId(newUser.getUserId())
        .createdAt(newUser.getCreatedAt())
        .updatedAt(newUser.getUpdatedAt())
        .role(newUser.getRole())
        .build();
     }
     
  @Override
   public  String getUserRole(String email){
     User existingUser =  userRepository.findByEmail(email)
      .orElseThrow(()->new UsernameNotFoundException("User not found"+email));

    return existingUser.getRole();

    }

    @Override
   public  List<UserResponse>fetchUsersData(){
     
   return  userRepository.findAll()
    .stream()
    .map(user -> convertToResponse(user))
    .collect(Collectors.toList());

    }

    @Override
   public  void  deleteUser(String id){

     User existingUser  =  userRepository.findByUserId(id)
     .orElseThrow(()->new UsernameNotFoundException("User not found"));
     userRepository.delete(existingUser);
    }
    
}
