package com.ctoc.dummy.library.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ctoc.dummy.library.Entity.Aisle;
import com.ctoc.dummy.library.Entity.Book;
import com.ctoc.dummy.library.Entity.Library;
import com.ctoc.dummy.library.repository.AisleRepository;
import com.ctoc.dummy.library.repository.BookRepository;
import com.ctoc.dummy.library.repository.LibraryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibraryService {

    private final LibraryRepository libraryRepository;
    private final AisleRepository aisleRepository;
    private final BookRepository bookRepository;

    @Autowired
    public LibraryService(LibraryRepository libraryRepository, AisleRepository aisleRepository, BookRepository bookRepository) {
        this.libraryRepository = libraryRepository;
        this.aisleRepository = aisleRepository;
        this.bookRepository = bookRepository;
        }

    // 1. Get all aisles based on library
    public List<Aisle> getAislesByLibrary(int libraryId) {
        Library lib = libraryRepository.findById(libraryId)
                .orElseThrow(() -> new RuntimeException("Library not found"));

        return aisleRepository.findByLibrary(lib);
    }

    // 2. Save library
    public Library saveLibrary(Library library) {
        return libraryRepository.save(library);
    }

    // 3. Update library
    public Library updateLibrary(Library library) {
        return libraryRepository.save(library);
    }

    // 4. Get all books based on aisle
    public List<Book> getBooksByAisle(int aisleId) {
        Aisle aisle = aisleRepository.findById(aisleId)
                .orElseThrow(() -> new RuntimeException("Aisle not found"));

        return bookRepository.findByAisles(aisle);
    }

    // 6. Get ALL libraries
    public List<Library> getAllLibraries() {
        return libraryRepository.findAll();
    }
}
