package com.chethu.Library.Management.System.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.query.Param;

import com.chethu.Library.Management.System.entity.Library;

public interface LibraryRepository extends JpaRepository<Library, Integer> {

	public Library findByTitle(String title);
	
	public List<Library> findByTitleContaining(String title);
	
	public Library findByAuthorIgnoreCase(String author);
	
	public List<Library> findByGenre(String genre);
	
	public List<Library> findByAuthorAndGenre(String author,String genre);
	
	public List<Library> findByPriceGreaterThan(BigDecimal price);
	
	public List<Library> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
	
	public List<Library> findByAvailabelTrue();
	
	@NativeQuery("select * from library where published_Year>:year")
	public List<Library> findBooksPublisheAfterYear(@Param("year") Integer year);
}
