package com.MyBlog.Services.implement;

import com.MyBlog.Entity.Users;
import com.MyBlog.Exceptions.*;
import com.MyBlog.Repositories.UserRepositroy;
import com.MyBlog.Services.userService;
import com.MyBlog.payload.usersDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class userImplementation implements userService {


    @Autowired
    protected UserRepositroy userRepo;
    @Autowired
    private ModelMapper modelmapper;
    @Override
   public usersDto createUser(usersDto userDto){
        Users user1 = this.Dto_to_users(userDto);
      Users saveduser =   userRepo.save(user1);

        return this.user_to_Dto(saveduser);
    }

    public usersDto updateUser(usersDto userDto, Integer userid) {
        Users user = this.userRepo.findById(userid)
                .orElseThrow(() -> new ResourceNotFoundException("Users", "id", userid));

        // Update other fields
        user.setPassword(userDto.getPassword());
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setAbout(userDto.getAbout());

        Users updatedUser = this.userRepo.save(user);
        return this.user_to_Dto(updatedUser);
    }

    public usersDto getUser(Integer userid){
        Users user1 = this.userRepo.findById(userid).orElseThrow(()-> new ResourceNotFoundException("Users", "id",userid));
        return this.user_to_Dto(user1);

    }
   public boolean deleteUser(Integer userid){
       Users user1 = this.userRepo.findById(userid).orElseThrow(()-> new ResourceNotFoundException("Users", "id",userid));
       this.userRepo.delete(user1);
       return true;

    }
   public List<usersDto> getAll(){
     List<Users> listUser = this.userRepo.findAll();
     List<usersDto> DtoList = listUser.stream().map(user -> this.user_to_Dto(user)).collect(Collectors.toList());
     return DtoList;
    }
    public Users Dto_to_users(usersDto temp){
        Users user = this.modelmapper.map(temp , Users.class);
//        user.setId(temp.getId());
//        user.setName( temp.getName());
//        user.setEmail(temp.getEmail());
//        user.setAbout(temp.getAbout());
//        user.setPassword(temp.getPassword());
        return  user;
    }
    public usersDto user_to_Dto(Users temp)
    {
        usersDto temp1 = this.modelmapper.map(temp , usersDto.class);
//        temp1.setId(temp.getId());
//        temp1.setName(temp.getName());
//        temp1.setPassword(temp.getPassword());
//        temp1.setEmail(temp.getEmail());
//        temp1.setAbout(temp.getAbout());

        return temp1;
    }

}
