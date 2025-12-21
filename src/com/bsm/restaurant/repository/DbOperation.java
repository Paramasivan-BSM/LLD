package com.bsm.restaurant.repository;

import com.bsm.restaurant.model.User;
import com.bsm.restaurant.utillities.Jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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

    public  boolean findUser(User e){

        try {
            PreparedStatement ps =  conn.prepareStatement("select * from user where  name=? AND password = ?");

            ps.setString(1,e.username());
            ps.setInt(2,e.password());

             ResultSet rs =  ps.executeQuery();

            if (rs.next()){
                IO.print("User Found");

                IO.print(rs.getString("name"));
                IO.println(rs.getInt("password"));

                return  true;

            }








        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return false;
    }

}
