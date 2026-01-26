package com.noticketmaster.noticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.noticketmaster.noticket.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
