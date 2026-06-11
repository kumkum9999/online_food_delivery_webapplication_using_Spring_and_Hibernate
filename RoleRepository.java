package com.online.shopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.online.shopping.model.Role;

//public interface RoleRepository {
	public interface RoleRepository extends JpaRepository<Role , Integer>{
}
