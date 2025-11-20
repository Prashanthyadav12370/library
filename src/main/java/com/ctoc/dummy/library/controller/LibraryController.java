package com.ctoc.dummy.library.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ctoc.dummy.library.Entity.Aisle;
import com.ctoc.dummy.library.Entity.Book;
import com.ctoc.dummy.library.Entity.Library;
import com.ctoc.dummy.library.service.LibraryService;

@RestController
@RequestMapping("/library")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }


    // 1. GET all books based on specific aisle and library
    @SuppressWarnings("unchecked")
	@GetMapping("/{libraryName}/{aisleName}/books")
    public List<Book> getBooksByAisleAndLibrary(
            @PathVariable String libraryName,
			@PathVariable String aisleName) {

		if (libraryName.equalsIgnoreCase("CENTRAL LIBRARY")) {
			Library library = libraryService.getAllLibraries().stream()
					.filter(l -> l.getLibraryName().equals(libraryName)).findFirst()
					.orElseThrow(() -> new RuntimeException("Library Not Found"));

			if (aisleName.equalsIgnoreCase("NATURAL HISTORY")) {

				Aisle aisle = library.aisles.stream()
						.filter(a -> a.getAisleName()
						.equals(aisleName)).findFirst()
						.orElseThrow(() -> new RuntimeException("Aisle Not Found"));

				return libraryService.getBooksByAisle(aisle.getAisleId());

			} else {
				return (List<Book>) new RuntimeException("Aisle Not Found");
			}
		} else {
			return (List<Book>) new RuntimeException("Library Not Found");
		}

	}

    // 2. Save Library (POST)
    @PostMapping
    public Library saveLibrary(@RequestBody Library library) {
        return libraryService.saveLibrary(library);
    }

    // 3. Update Library (PUT)
    @PutMapping("/UpdateLibraries")
    public Library updateLibrary(@RequestBody Library library) {
        return libraryService.updateLibrary(library);
    }

    // 4. Get all libraries (GET)
    @GetMapping("/getAllLibraries")
    public List<Library> getAllLibraries() {
        return libraryService.getAllLibraries();
    }
}
