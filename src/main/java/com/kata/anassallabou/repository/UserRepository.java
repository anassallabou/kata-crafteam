package com.kata.anassallabou.repository;

import com.kata.anassallabou.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
