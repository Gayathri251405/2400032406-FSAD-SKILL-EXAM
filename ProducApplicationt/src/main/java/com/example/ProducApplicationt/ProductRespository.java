package com.example.ProducApplicationt;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRespository extends JpaRepository<Product,Integer>
{
	List<Product> findByCategory(String Category);
	List<Product> findByPriceBetween(double min, double max);
	
	@Query("Select p from Product p order by p.price ASC")
	List<Product> getProductByPrice();
	
	@Query("Select p from Product p Where p.price>:price")
	List<Product> getProductAbovePrice(@Param("price")float price);
	
	@Query("Select p from Product p Where p.category=:Category")
	List<Product> getProductByCategory(@Param("category")String Category);
	
	

}
