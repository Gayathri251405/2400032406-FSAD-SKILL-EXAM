package com.example.ProducApplicationt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	@Autowired
	ProductRespository pr;
	
	public void insert(Product p) {
		pr.save(p);
	}

}
