package com.ctoc.dummy.library.Entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

    @Entity
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Library {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int libraryId;
	    private String libraryName;

	    public String getLibraryName() {
			return libraryName;
		}

		public void setLibraryName(String libraryName) {
			this.libraryName = libraryName;
		}

		@OneToMany(mappedBy = "library", cascade = CascadeType.ALL)
		public List<Aisle> aisles = new ArrayList<>();

	}

