package com.app.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.bookstore.entity.Book;
import com.app.bookstore.repository.BookRepository;

@Service
public class BookService {
	private BookRepository rp; 
	
	public BookRepository getRp() {
		return rp;
	}
	@Autowired
	public void setRp(BookRepository rp) {
		this.rp = rp;
	}

	public void savebook( Book a) {
		rp.save(a);
	}
	
	public List<Book> getallBook() {
		 return rp.findAll();
	}
	
	public Book getbookbyid( int id){
		return rp.findById(id).get();
		
	}
	public void deletebookbyid( int id){
		rp.deleteById(id);
		
	}

}
