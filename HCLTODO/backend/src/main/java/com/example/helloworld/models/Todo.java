//package com.example.helloworld.models;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.Id;
//import jakarta.validation.constraints.Email;
//import lombok.Data;
//import org.antlr.v4.runtime.misc.NotNull;
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.validation.constraints.NotBlank;
//
//@Entity
//@Data
//public class Todo {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @NotNull
//    @NotBlank
//    private String title;
//
////    @NotNull
////    @NotBlank
////    private String description;
//
//    private Boolean isCompleted;
//
////    @Email
////    private String email;
//
//}



package com.example.helloworld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @NotBlank
    private String title;

    private Boolean isCompleted;
}
