package com.example.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.BookEntity;

@Repository
public interface BookRepo extends MongoRepository<BookEntity, String>{
	
	public BookEntity findByBookId(Integer bookId);
}
