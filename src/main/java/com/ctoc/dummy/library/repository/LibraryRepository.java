package com.ctoc.dummy.library.repository;

import java.util.List;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import com.ctoc.dummy.library.Entity.Library;



@Repository
public interface LibraryRepository extends JpaRepository<Library, Integer> {

    @Query("SELECT l FROM Library l WHERE l.libraryName LIKE %:name%")
    List<Library> findByLibraryNameLike(@Param("name") String name);
}

