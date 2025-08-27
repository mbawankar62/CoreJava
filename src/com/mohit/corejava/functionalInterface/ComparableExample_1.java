package com.mohit.corejava.functionalInterface;

import java.util.*;

class Movie implements Comparable<Movie> {
	
	private String name;
	private double rating;
	private int year;

	// Constructor
	public Movie(String name, double rating, int year) {
		this.name = name;
		this.rating = rating;
		this.year = year;
	}

	// Implementation of the compareTo method for default sorting by year
	public int compareTo(Movie movie) {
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

public class ComparableExample_1 {
	public static void main(String[] args) {
		// Create a list of movies
		ArrayList<Movie> movie = new ArrayList<>();
		movie.add(new Movie("Star Wars", 8.7, 1977));
		movie.add(new Movie("Empire Strikes Back", 8.8, 1980));
		movie.add(new Movie("Return of the Jedi", 8.4, 1983));

		// Sort movies using Comparable's
		// compareTo method by year
		Collections.sort(movie);

		// Display the sorted list of movies
		System.out.println("------Movies after sorting by year:-------");
		for (Movie m : movie) {
			System.out.println(m.getName() + " " + m.getRating() + " " + m.getYear());
		}
		
		//Using Java 1.8
		movie.stream()
        .sorted() // uses compareTo()
        .forEach(System.out::println);
		
		movie.stream()
		.sorted(Comparator.comparingDouble(m -> m.getRating()))  // no need for compareTo()
        .forEach(System.out::println);
		
		
		//or
		movie.stream()
	    .sorted(Comparator.comparingDouble(Movie::getRating))
	    .forEach(System.out::println);
		
		movie.stream()
	    .sorted(Comparator.comparingInt(Movie::getYear)
	                  .thenComparingDouble(Movie::getRating)
	                  .thenComparing(Movie::getName))
	    .forEach(System.out::println);

		
		movie.stream()
	    .sorted(Comparator.comparingInt(Movie::getYear).reversed()
	                  .thenComparing(Comparator.comparingDouble(Movie::getRating).reversed())
	                  .thenComparing(Movie::getName))
	    .forEach(System.out::println);



	}
}