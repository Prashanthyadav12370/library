package com.ctoc.dummy.library.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ctoc.dummy.library.Entity.Aisle;
import com.ctoc.dummy.library.Entity.Library;

@Repository
public interface AisleRepository extends JpaRepository<Aisle, Integer> {

    List<Aisle> findByLibrary(Library library);
}
