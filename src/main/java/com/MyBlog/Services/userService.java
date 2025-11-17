package com.MyBlog.Services;

import com.MyBlog.payload.usersDto;

import java.util.List;

public interface userService {
    usersDto createUser(usersDto user);
    usersDto updateUser(usersDto user, Integer userid);
    usersDto getUser(Integer userid);
    boolean deleteUser(Integer userid);

    List<usersDto> getAll();
}
