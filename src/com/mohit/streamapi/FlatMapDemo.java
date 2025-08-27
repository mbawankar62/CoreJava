package com.mohit.streamapi;

import java.util.*;
import java.util.stream.*;

public class FlatMapDemo {

	public static void main(String[] args) {

		List<StudentFlatmap> students = Arrays.asList(
			    new StudentFlatmap("Alice", Arrays.asList("Math", "Science", "History")),
			    new StudentFlatmap("Bob", Arrays.asList("Math")),
			    new StudentFlatmap("Charlie", Arrays.asList("Science", "Art", "History", "English"))
			);

		
		// 1. Filter + Map  get names of students with > 2 subjects
		List<String> studentNames = students.stream()
		    .filter(student -> student.getSubjects().size() > 2)         // FILTER
		    .map(StudentFlatmap::getName)                                       // MAP
		    .collect(Collectors.toList());

		System.out.println("Students with more than 2 subjects: " + studentNames);

		// 2. flatMap - get a flat list of all subjects from all students
		List<String> allSubjects = students.stream()
		    .flatMap(student -> student.getSubjects().stream())          // FLATMAP
		    .distinct()
		    .collect(Collectors.toList());

		System.out.println("All subjects (no duplicates): " + allSubjects);

	}

}

class StudentFlatmap {
	
    private String name;
    private List<String> subjects;

    public StudentFlatmap(String name, List<String> subjects) {
        this.name = name;
        this.subjects = subjects;
    }

    public String getName() {
        return name;
    }

    public List<String> getSubjects() {
        return subjects;
    }
}



