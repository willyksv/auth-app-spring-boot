package com.auth.auth_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthAppApplication.class, args);
	}

}

//test register with postman http://localhost:8080/api/v1/auth/register

//    {
//    "username": "{{$randomUserName}}",
//    "password": "password123",
//    "role": "ROLE_USER"
//	  }



//test with postman http://localhost:8080/api/v1/auth/login
//    {
//    "username": "put the username",
//    "password": "password123"
//    }