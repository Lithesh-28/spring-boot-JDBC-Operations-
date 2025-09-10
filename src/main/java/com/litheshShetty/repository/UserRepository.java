package com.litheshShetty.repository;

import com.litheshShetty.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public boolean insertUser(User user){

        boolean status = false;
        try {
            String insertQuery = "insert into user(name,email,gender,city) values(?,?,?,?)";
            int count = jdbcTemplate.update(insertQuery, user.getName(), user.getEmail(), user.getGender(), user.getCity());
            if (count>0)
                status = true;
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return status;
    }

    public  boolean updateUser(User user){
        boolean status = false;
        try {
            String updateQuery = "update user set name = ? ,email = ? ,gender = ? where city = ?";
            int count = jdbcTemplate.update(updateQuery, user.getName(), user.getEmail(), user.getGender(), user.getCity());
            if (count>0)
                status = true;
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return status;
    }

    public boolean deleteUser(String city){
        boolean status = false;
        try {
            String deleteQuery = "delete from user where city = ?";
            int count = jdbcTemplate.update(deleteQuery,city);
            if (count>0)
                status = true;
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return status;
    }

    public List<User> selectQuery(){
        String selectAll = "Select * from user";
        return jdbcTemplate.query(selectAll,new UserMapper());
    }

    public static final class UserMapper implements RowMapper<User> {


        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setGender(rs.getString("gender"));
            user.setCity(rs.getString("city"));
            return user;
        }
    }

}
