package com.pos.app.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.pos.app.dto.AuthResponse;
import com.pos.app.dto.Authrequest;
import com.pos.app.service.AppUserDetailsService;
import com.pos.app.service.Userservice;
import com.pos.app.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AuthController {
    
 private final PasswordEncoder passwordEncoder;
 private final AuthenticationManager authenticationManager;
 private final AppUserDetailsService appUserDetailsService;
 private final JwtUtil jwtUtil;
 private final Userservice userService;

 

@PostMapping("/login")
public AuthResponse login(@RequestBody  Authrequest request) throws Exception{

    authenticate(request.getEmail(), request.getPassword());
    final UserDetails userDetails = appUserDetailsService.loadUserByUsername(request.getEmail());
    final String jwtToken = jwtUtil.generateToken(userDetails);
    String role =  userService.getUserRole(request.getEmail());
    return new AuthResponse(request.getEmail(), jwtToken, role);
}



 private  void  authenticate(String email,String password) throws  Exception{
     try{

  authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email,password));
     }catch(DisabledException e){
  throw new Exception("User disabled");
     }catch(BadCredentialsException e){
        throw  new ResponseStatusException(HttpStatus.BAD_REQUEST,"Email or password is incorrect");
     }
 }

  @PostMapping("/encode")  
  public String encodePassword(@RequestBody Map<String,String> req){
  return passwordEncoder.encode(req.get("password"));

  }

  
}
