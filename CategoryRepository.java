package com.online.shopping.repository;

//import java.util.Locale.Category;

import org.springframework.data.jpa.repository.JpaRepository;

import com.online.shopping.model.Category;

public interface CategoryRepository  extends JpaRepository<Category,Integer>{

}
