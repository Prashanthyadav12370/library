package com.ctoc.dummy.library.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ctoc.dummy.library.Entity.Aisle;
import com.ctoc.dummy.library.Entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findByAisles(Aisle aisle);
}

