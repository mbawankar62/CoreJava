package com.mohit.corejava.functionalInterface;

import java.util.*;import java.util.stream.Collector;
import java.util.stream.Collectors;

//Checking Comparable implementation required or not

class Moviee {
	private String name;
	private double rating;
	private int year;

	// Constructor
	public Moviee(String name, double rating, int year) {
		this.name = name;
		this.rating = rating;
		this.year = year;
	}

	// Implementation of the compareTo method for default sorting by year
	public int compareTo(Moviee movie) {
		// Sort movies in ascending order of year
		//return this.year - movie.year;
		return Integer.compare(this.year, movie.year);
	}

	// Getter methods
	public String getName() {
		return name;
	}

	public double getRating() {
		return rating;
	}

	public int getYear() {
		return year;
	}

	@Override
	public String toString() {
		return "Movie [name=" + name + ", rating=" + rating + ", year=" + year + "]";
	}
	
}

public class ComparableExample_2 {
	public static void main(String[] args) {
		// Create a list of movies
		ArrayList<Moviee> movie = new ArrayList<>();
		movie.add(new Moviee("Star Wars", 8.7, 1977));
		movie.add(new Moviee("Empire Strikes Back", 8.8, 1980));
		movie.add(new Moviee("Return of the Jedi", 8.4, 1983));

		// Sort movies using Comparable's
		// compareTo method by year --> implementation of Comparable is mandetory
		//Collections.sort(movie);

		// Display the sorted list of movies
		System.out.println("------Movies after sorting by year:-------");
		for (Moviee m : movie) {
			System.out.println(m.getName() + " " + m.getRating() + " " + m.getYear());
		}
		
		//Using Java 1.8
		//movie.stream()
        //.sorted() // uses compareTo() , implementation of Comparable is mandetory
        //.forEach(System.out::println);
		
		System.out.println("------Movies after sorting by name:-------");
	    // Sort by title
		movie.stream()
	     .sorted(Comparator.comparing(Moviee::getName))  
	     .forEach(System.out::println);

		// or by rating
		
		System.out.println("------Movies after sorting by rating:-------");
		movie.stream()
	     .sorted(Comparator.comparingDouble(Moviee::getRating))
	     .forEach(System.out::println);
		
		System.out.println("------Movies after sorting by rating:-------");
		movie.stream()
		.sorted(Comparator.comparingDouble(m -> m.getRating()))  // no need for compareTo()
        .forEach(System.out::println);
		
		System.out.println("------Movies after sorting by year -> rating->name-------");
		movie.stream()
	    .sorted(Comparator.comparingInt(Moviee::getYear)
	                  .thenComparingDouble(Moviee::getRating)
	                  .thenComparing(Moviee::getName))
	    .forEach(System.out::println);

		System.out.println("------Movies after sorting by year: reverse-------");
		movie.stream()
	    .sorted(Comparator.comparingInt(Moviee::getYear).reversed()
	                     .thenComparing(Comparator.comparingDouble(Moviee::getRating).reversed())
	                  .thenComparing(Moviee::getName))
	    .forEach(System.out::println);


		 // Java 8: Sort by age using lambda (same result)
		movie.sort((s1, s2) -> Integer.compare(s1.getYear(), s2.getYear()));
        System.out.println("Sorted movie by year (lambda): " + movie);
        
        movie.stream().sorted((Comparator.comparing(Moviee::getYear))).collect(Collectors.toList());
        System.out.println("Sorted by year (method reference): " + movie);

        //Java 8: Sort by name using Comparator.comparing and method reference
        movie.sort(Comparator.comparing(Moviee::getName));
        System.out.println("Sorted by name (method reference): " + movie);
        
        movie.stream().sorted((Comparator.comparing(Moviee::getName))).collect(Collectors.toList());
        System.out.println("Sorted by name (method reference): " + movie);
	}
}
