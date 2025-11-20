package com.ctoc.dummy.library.Entity;

import java.util.ArrayList;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Aisle {

	    @Id
	    private int aisleId;
	    private String aisleName;

	    public String getAisleName() {
			return aisleName;
		}

		public void setAisleName(String aisleName) {
			this.aisleName = aisleName;
		}

		@ManyToOne
	    @JoinColumn(name = "library_id")
	    private Library library;

	    @ManyToMany
	    @JoinTable(
	        name = "aisle_book",
	        joinColumns = @JoinColumn(name = "aisle_id"),
	        inverseJoinColumns = @JoinColumn(name = "book_id")
	    )
	    private List<Book> books = new ArrayList<>();

		public int getAisleId() {
			
			return 0;
		}

		

		
	}

