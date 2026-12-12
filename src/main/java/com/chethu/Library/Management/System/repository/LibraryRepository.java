package com.chethu.Library.Management.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chethu.Library.Management.System.entity.Library;

public interface LibraryRepository extends JpaRepository<Library, Integer> {

}
