package com.bsm.restaurant.services;

import com.bsm.restaurant.model.User;
import com.bsm.restaurant.repository.DbOperation;
import com.bsm.restaurant.utillities.Jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AuthService {

    DbOperation DBO = new DbOperation();

    public  void createAccount(User e){


DBO.save(e);








    }

    public boolean logIn(User e){

      boolean authStatus =   DBO.findUser(e);

      return  authStatus;

    }
}
