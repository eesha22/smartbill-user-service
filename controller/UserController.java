package com.smartbill.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

import com.smartbill.user_service.model.User;

import com.smartbill.user_service.service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class UserController {

  @Autowired
  private UserService userService;

  //Create user	POST
  @PostMapping("/users")
  public User saveUser(@Valid @RequestBody User user){
    return userService.createUser(user);
  }
  
  //Get all users	GET
  @GetMapping("/users")
  public List<User> fetchUserList(){
      return userService.fetchUserList();
  }
  
  //Get by id	GET	
  @GetMapping("/users/{id}")
  public User getUserById(@PathVariable("id") Long userId) {
      return userService.getUserById(userId);
  }
  
  //Update user	PUT
  @PutMapping("/users/{id}")
  public User updateUser(@RequestBody User user,@PathVariable("id") Long userId){
    return userService.updateUser(user,userId);
  }

  //Delete user	DELETE
  @DeleteMapping("/users/{id}")
  public String deleteUserById(@PathVariable("id") Long userId){
    userService.deleteUserById( userId);
    return "successfully deleted";
  }
  
}

/*
  #	Endpoint	            HTTP Method	URL		What it does        status
  1	Create user	POST		   /users		        Save new user       done
  2	Get all users	GET		  /users		        Fetch all users     done
  3	Get by id	GET		      /users/{id}	      Fetch one user      done
  4	Update user	PUT		    /users/{id}	      Update a user       done
  5	Delete user	DELETE		/users/{id}	      Delete a user       
*/
