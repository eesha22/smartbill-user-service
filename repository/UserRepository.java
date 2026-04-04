package com.smartbill.user_service.repository;

import com.smartbill.user_service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User , Long> {
  
  // No code needed here!
    // JpaRepository gives you these for free:
    // save(user)        → INSERT or UPDATE
    // findById(id)      → SELECT WHERE id = ?
    // findAll()         → SELECT * FROM users
    // deleteById(id)    → DELETE WHERE id = ?
    // existsById(id)    → check if exists

}
