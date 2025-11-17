package com.MyBlog.Controller;

import com.MyBlog.JwtAuthantication.JwtAuthRequest;
import com.MyBlog.JwtAuthantication.JwtAuthResponse;
import com.MyBlog.JwtAuthantication.JwtTokenHelper;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private JwtTokenHelper jwtTokernHelper;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/Login")
    public ResponseEntity<JwtAuthResponse>createToken(@RequestBody JwtAuthRequest request){
        this.authenticat(request.getUsername(),request.getPassword());

        UserDetails userDetails =  this.userDetailsService.loadUserByUsername(request.getUsername());
        String generateTokern = this.jwtTokernHelper.generateToken(userDetails);
        JwtAuthResponse response = new JwtAuthResponse();
        response.setToken(generateTokern);
        return new ResponseEntity<JwtAuthResponse>(response, HttpStatus.OK);
    }
    private void authenticat(String username, String password){
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username,password);

            this.authenticationManager.authenticate(authenticationToken);

    }
}
