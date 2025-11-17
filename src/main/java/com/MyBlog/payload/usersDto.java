package com.MyBlog.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class usersDto {

    private int id;

    @NotEmpty
    private String name;
    @Email
    private String email;
    @NotNull
    @Size(min=4 , message = "must be contain 4 letter")
    private String password;
    @NotNull
    private String about;
}
