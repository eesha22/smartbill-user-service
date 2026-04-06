package com.smartbill.user_service.service;

import java.util.List;
import java.util.Objects;

import com.smartbill.user_service.exception.ResourceNotFoundException;
import com.smartbill.user_service.model.User;
import com.smartbill.user_service.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
  
  @Autowired
  private UserRepository userRepository;

    // Save operation
    public User createUser(User user){
      return userRepository.save(user);
    }

    // Read operation
    public List<User> fetchUserList(){
      return userRepository.findAll();
    }

    // Get User By Id
    public User getUserById(Long userId){
      return userRepository.findById(userId)
      .orElseThrow(()-> new ResourceNotFoundException ("User not found having ID "+ userId));
    }
    
    // Update operation
    public User updateUser(User user, Long userId){
      User userDB = userRepository.findById(userId)
      .orElseThrow(()-> new ResourceNotFoundException ("User not found having ID "+ userId));

      if(Objects.nonNull(user.getName()) 
        && !"".equalsIgnoreCase(user.getName())){
          userDB.setName(user.getName());
        }
      
      if(Objects.nonNull(user.getEmail()) 
        && !"".equalsIgnoreCase(user.getEmail())){
          userDB.setEmail(user.getEmail());
        }
      
      if(Objects.nonNull(user.getPassword()) 
        && !"".equalsIgnoreCase(user.getPassword())){
          userDB.setPassword(user.getPassword());
        }

      return userRepository.save(userDB);
    }

    // Delete operation
    public void deleteUserById(Long userId){
      userRepository.deleteById( userId);
    }

}
