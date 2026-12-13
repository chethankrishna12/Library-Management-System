package com.chethu.Library.Management.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.chethu.Library.Management.System.dto.ResponseStructure;
import com.chethu.Library.Management.System.entity.Library;
import com.chethu.Library.Management.System.service.LibraryService;

@RestController
public class LibraryController {

	@Autowired
	LibraryService service;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Library>> save(@RequestBody Library L) {
		service.save(L);
		ResponseStructure<Library> rs = new ResponseStructure<Library>();
		rs.setStatus(HttpStatus.CREATED.value());
		rs.setMessage("Data Saved Successfully");
		rs.setData(L);
		return new ResponseEntity<ResponseStructure<Library>>(rs, HttpStatus.CREATED);
	}

	@GetMapping("/find")
	public List<Library> findAll() {
		return service.find();
	}

	@GetMapping("/find/{id}")
	public Library findById(@PathVariable int id) {
		return service.findById(id);
	}

	@PostMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<Library>> update(@PathVariable int id, @RequestBody Library l) {
		service.update(id, l);
		ResponseStructure<Library> rs = new ResponseStructure<Library>();
		rs.setMessage("Data Updated Successfully");
		return new ResponseEntity<ResponseStructure<Library>>(rs, HttpStatus.OK);
	}

	@DeleteMapping("delete")
	public ResponseEntity<ResponseStructure<Library>> delete() {
		service.delete();
		ResponseStructure<Library> rs = new ResponseStructure<Library>();
		rs.setMessage("All your data got deleted successfully");
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	@DeleteMapping("delete/{id}")
	public ResponseEntity<ResponseStructure<Library>> deleteById(@PathVariable int id) {
		service.deleteById(id);
		ResponseStructure<Library> rs = new ResponseStructure<Library>();
		rs.setMessage("Data at id :" + id + " got deleted successfully");
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	@GetMapping("/book/{name}")
	public ResponseEntity<ResponseStructure<Library>> findByName(@PathVariable String name) {
		ResponseStructure<Library> rs = new ResponseStructure<>();
		rs.setMessage("Book found successfully");
		rs.setData(service.findByTitle(name));
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

}
