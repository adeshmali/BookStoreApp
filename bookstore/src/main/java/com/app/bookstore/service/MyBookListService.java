package com.app.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.bookstore.entity.MyBookList;
import com.app.bookstore.repository.MyBookRepository;

@Service
public class MyBookListService {
	
	private MyBookRepository rp1;
	
	public MyBookRepository getRp1() {
		return rp1;
	}
	@Autowired
	public void setRp1(MyBookRepository rp1) {
		this.rp1 = rp1;
	}

	public void save(MyBookList s) {
		rp1.save(s);
		
	}

	public void deletebyid(int s) {
		rp1.deleteById(s);
		
	}
	public List<MyBookList> getallbook() {
		return  rp1.findAll();
		
	}
}
