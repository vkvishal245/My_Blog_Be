package com.MyBlog.Controller;

import com.MyBlog.Services.userService;
import com.MyBlog.payload.usersDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private userService userservice;

    // create user
    @PostMapping("/")
    public ResponseEntity<usersDto> createUser(@Valid @RequestBody usersDto userDto){
            usersDto createduser = this.userservice.createUser(userDto);
            return new ResponseEntity<>(createduser, HttpStatus.CREATED);
    }



    // get all user
    @GetMapping("/all")
    public List<usersDto> getallUsers(){
        List<usersDto> temp = userservice.getAll();
        return temp;
    }



    // update user
    @PutMapping("/{userId}")
    public ResponseEntity<usersDto> updateUsers(@Valid @RequestBody usersDto userDto, @PathVariable Integer userId){
       usersDto temp = this.userservice.updateUser(userDto , userId);
       return ResponseEntity.ok(temp);

    }


    // get user

    @GetMapping("/{userId}")
    public usersDto getoneUser(@PathVariable Integer userId){
        return  this.userservice.getUser(userId);

    }

    @DeleteMapping("/{userId}")
    public boolean deleteuser(@PathVariable Integer userId){
      userservice.deleteUser(userId);
      return true;

    }



}
