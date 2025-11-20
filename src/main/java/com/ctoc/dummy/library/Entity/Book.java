package com.ctoc.dummy.library.Entity;

import java.util.ArrayList;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Book {

	    @Id
	    private int bookId;
	    private String bookName;

	    public String getBookName() {
			return bookName;
		}

		public void setBookName(String bookName) {
			this.bookName = bookName;
		}

		@ManyToMany(mappedBy = "books")
	    private List<Aisle> aisles = new ArrayList<>();

		
	}

