package com.bsm.restaurant.controller;

import com.bsm.restaurant.model.User;
import com.bsm.restaurant.services.AuthService;

import java.util.Scanner;

public class AuthController {

    Scanner scr;

    AuthService authService = new AuthService();




    public AuthController(Scanner scr){
        this.scr = scr;


    }

   public void signUp(){

        IO.println("Enetr UserName");
       String name =  scr.next();
       scr.nextLine();
       IO.println("Enetr Password");
       int password = scr.nextInt();




        authService.createAccount(new User(name,password));


    }

    public  boolean signIn(){

        IO.println("UserName");
        String name = scr.next();
        scr.nextLine();
        IO.println("Password");
        int password = scr.nextInt();


        return authService.logIn(new User(name,password));

    }



}
