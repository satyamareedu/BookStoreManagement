package com.bookstore.repository;

import com.bookstore.entity.MyBooklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MyBookRepository  extends JpaRepository<MyBooklist, Integer>{
}
