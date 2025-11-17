package com.MyBlog.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Categories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="title")
    private String Categoriestitle;

    @Column(name = "description" , nullable = false)
    private String Categories_Description;

    @OneToMany(mappedBy = "category" , cascade = CascadeType.ALL)
    private List<Post> post = new ArrayList<>();

}
