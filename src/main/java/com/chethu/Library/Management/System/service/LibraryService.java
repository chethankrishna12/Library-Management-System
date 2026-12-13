package com.chethu.Library.Management.System.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chethu.Library.Management.System.entity.Library;
import com.chethu.Library.Management.System.repository.LibraryRepository;

@Service
public class LibraryService {

	@Autowired
	LibraryRepository repo;

	public Library save(Library L) {
		return repo.save(L);
	}

	public List<Library> find() {
		return repo.findAll();
	}

	public Library findById(int id) {
		Optional<Library> li = repo.findById(id);
		if (li.isPresent()) {
			return li.get();
		}
		throw new RuntimeException("Library details at id: " + id + " Not Found");
	}

	public Library update(int id, Library li) {
		Optional<Library> lib = repo.findById(id);
		if (lib.isPresent()) {
			Library exist = lib.get();
			if (li.getAuthor() != null) {
				exist.setAuthor(li.getAuthor());
			}
			if (li.getGenre() != null) {
				exist.setGenre(li.getGenre());
			}
			if (li.getPrice() != null) {
				exist.setPrice(li.getPrice());
			}
			if (li.getPublishedYear() != null) {
				exist.setPublishedYear(li.getPublishedYear());
			}
			if (li.getTitle() != null) {
				exist.setTitle(li.getTitle());
			}
			if (li.getAvailabel() != null) {
				exist.setAvailabel(li.getAvailabel());
			}

			return repo.save(exist);

		}
		throw new RuntimeException("Library details at id: " + id + " Not Found");
	}

	public void delete() {
		repo.deleteAll();
	}

	public void deleteById(int id) {
		Optional<Library> li = repo.findById(id);
		if (li.isPresent()) {
			repo.deleteById(id);
		} else {
			throw new RuntimeException("Library details at id: " + id + " Not Found");
		}
	}

	public Library findByTitle(String title) {
		Library lib = repo.findByTitle(title);
		if (lib == null) {
			throw new RuntimeException("No book found with title: " + title);
		}
		return lib;
	}

	public List<Library> findByTitleContaining(String title) {
		List<Library> lib = repo.findByTitleContaining(title);
		if (lib.isEmpty()) {
			throw new RuntimeException("No books found with title containing: " + title);
		}
		return lib;
	}

	public Library findByAuthorIgnoreCase(String author) {
		Library lib = repo.findByAuthorIgnoreCase(author);
		if (lib == null) {
			throw new RuntimeException("No books found for author: " + author);
		}
		return lib;
	}

	public List<Library> findByGenre(String genre) {
		List<Library> lib = repo.findByGenre(genre);
		if (lib.isEmpty()) {
			throw new RuntimeException("No books found for genre: " + genre);
		}
		return lib;
	}

	public List<Library> findByAuthorAndGenre(String author, String genre) {
		List<Library> lib = repo.findByAuthorAndGenre(author, genre);
		if (lib.isEmpty()) {
			throw new RuntimeException("No books found for author: " + author + " and genre: " + genre);
		}
		return lib;
	}

	public List<Library> findByPriceGreaterThan(BigDecimal price) {
		List<Library> lib = repo.findByPriceGreaterThan(price);
		if (lib.isEmpty()) {
			throw new RuntimeException("No books found with price greater than: " + price);
		}
		return lib;
	}

	public List<Library> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice) {
		List<Library> lib = repo.findByPriceBetween(minPrice, maxPrice);
		if (lib.isEmpty()) {
			throw new RuntimeException("No books found with price between " + minPrice + " and " + maxPrice);
		}
		return lib;
	}

	public List<Library> findByAvailableTrue() {
		List<Library> lib = repo.findByAvailabelTrue();
		if (lib.isEmpty()) {
			throw new RuntimeException("No available books found");
		}
		return lib;
	}

	public List<Library> findBooksPublisheAfterYear(Integer year) {
		List<Library> lib = repo.findBooksPublisheAfterYear(year);
		if (lib.isEmpty()) {
			throw new RuntimeException("No books found published after year: " + year);
		}
		return lib;
	}

}
