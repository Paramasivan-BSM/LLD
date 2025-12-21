package com.bsm.restaurant.repository;

import com.bsm.restaurant.model.User;
import com.bsm.restaurant.utillities.Jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DbOperation {

    Connection conn = Jdbc.getConnection();
    public void save(User e){


        try{

            PreparedStatement stmt =  conn.prepareStatement("insert into user(name,password) values(?,?)");
            stmt.setString(1,e.username());
            stmt.setInt(2,e.password());



            if (stmt.execute()){
                IO.println("User Account Created");
            }




        }
        catch (Exception error){

            IO.println(error.getMessage());

        }



    }

}
