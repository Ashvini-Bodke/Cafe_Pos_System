package com.pos.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.pos.app.dto.UserRequest;
import com.pos.app.dto.UserResponse;
import com.pos.app.service.Userservice;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class UserController {

private final Userservice userService;


@PostMapping("/register")
@ResponseStatus(HttpStatus.CREATED)
public UserResponse registerUser(@RequestBody UserRequest request){

    try{
         
         request.setRole("ROLE_ADMIN");
         return userService.createUser(request);
    }catch(Exception e){

        throw  new ResponseStatusException(HttpStatus.BAD_REQUEST,"Unable to create user"+e.getMessage());

    }
     
}

@GetMapping("/users")
public List<UserResponse> fetchUsers(){
return userService.fetchUsersData();
}

@DeleteMapping("/users/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void deleteUser(@PathVariable String id){
 try {
    userService.deleteUser(id); 
 } catch (Exception e) {

    throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found");
    
 }

}
    
}
