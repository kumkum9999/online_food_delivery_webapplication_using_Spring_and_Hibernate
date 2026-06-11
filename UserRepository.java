package com.online.shopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.online.shopping.model.User;

//public interface UserRepository {
	public interface UserRepository extends JpaRepository<User,Integer>{
	}

