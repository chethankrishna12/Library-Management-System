package com.chethu.Library.Management.System.service;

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
			if(li.getAvailabel()!=null) {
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
}
