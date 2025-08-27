package com.mohit.streamapi;

public class StreamPractise {

	public static void main(String[] args) {

		/*
		 * Stream Practice Questions with Comments
		 */

		// Write a program to print the count of each character in a String?                            // Count characters using Streams
		// Write a Program to find the Maximum element in an array?                                     // Find max element using Streams
		// How to check if list is empty in Java 8 using Optional, if not null iterate and print?       // Optional + Stream handling
		// How to find only duplicate elements with count from String ArrayList in Java8?                // Find duplicates and count using Streams
		// How to count each element/word from the String ArrayList in Java8?                            // Count elements using groupingBy
		// How to convert a List of objects into a Map with duplicated keys in sorted order?             // Convert list to sorted Map
		// How to use map to convert object into Uppercase in Java 8?                                    // Convert to uppercase using map()
		// Write a Java 8 program to sort an array and convert the sorted array into Stream?             // Sort array and stream it
		// Java 8 program to perform cube on list elements and filter numbers > 50?                      // Cube and filter using Streams
		// Write a Java 8 program to concatenate two Streams?                                             // Concatenate streams using Stream.concat()
		// How to get the current date and time using Java 8 Date and Time API?                          // Use LocalDateTime.now()
		// Given an array, return true if any value appears twice, false if all elements are distinct?   // Check for duplicates using distinct().count()
		// Sort a list of integers in descending order using Stream functions?                           // Sort in descending order
		// Sort a list of integers using Stream functions?                                                // Sort in ascending order
		// Given a String, find the first repeated character using Streams?                              // Find first repeated character
		// Given a String, find the first non-repeated character using Streams?                          // Find first non-repeated character
		// Find max value element from a list of integers using Stream functions?                        // Use max() with Comparator
		// Find total number of elements in list using Stream functions?                                 // Use count()
		// Find the first element of the list using Stream functions?                                    // Use findFirst()
		// Find all numbers starting with 1 using Stream functions?                                      // Use filter with startsWith()
		// Find all even numbers from a list using Stream functions?                                     // Use filter for even numbers
		// Filter even numbers from a list?                                                              // Use filter(n -> n % 2 == 0)
		// Find the maximum number from a list of integers?                                              // Use max()
		// Sort a list of integers in descending order?                                                  // Use sorted(Comparator.reverseOrder())
		// Count strings starting with prefix "A"?                                                       // Use filter and count()
		// Find the first non-repeated character in a string?                                            // Use groupingBy + filter
		// Convert all strings in a list to uppercase?                                                   // Use map(String::toUpperCase)
		// Calculate sum of all numbers in a list?                                                       // Use mapToInt().sum()
		// Check if any string in a list contains “API”?                                                 // Use anyMatch()
		// Identify duplicate elements in a list?                                                        // Use groupingBy + filter
		// Group a list of strings based on their length?                                                // Use groupingBy(String::length)
		// Flatten a list of lists into a single list?                                                   // Use flatMap()
		// Concatenate all strings in a list into a single string?                                       // Use Collectors.joining()
		// Find the longest string in a list?                                                            // Use max(Comparator.comparing(String::length))
		// Count frequency of each character in a string?                                                // Use groupingBy with counting
		// Use parallel streams to compute sum of numbers?                                               // Use parallelStream().mapToInt().sum()
		// Create custom collector to join strings with a delimiter?                                     // Use Collectors.joining(delimiter)
		// Remove null values from a list using filter?                                                  // Use filter(Objects::nonNull)
		// Calculate average of a list of integers?                                                      // Use mapToInt().average()
		// Convert list of strings to map with string as key and length as value?                        // Use Collectors.toMap()
		// Partition numbers into even and odd?                                                          // Use Collectors.partitioningBy()
		// Find 3rd largest element in a list?                                                           // Use sorted().skip(2).findFirst()
		// Find all palindromes in a list of strings?                                                    // Use filter with equalsIgnoreCase(reverse)
		// Reverse each string in a list?                                                                // Use map(str -> new StringBuilder(str).reverse())
		// Filter map entries with values > 10 and collect keys into list?                               // Use entrySet().stream().filter().map()
		// Remove duplicates from a list using distinct()?                                               // Use distinct()
		// Find the most frequent character in a string?                                                 // Use groupingBy + max()
		// Find common elements between two lists?                                                       // Use retainAll() or filter with contains()
		// Calculate sum of squares of even numbers in a list?                                           // Use filter + map + sum
		// Partition strings into palindromes and non-palindromes?                                       // Use partitioningBy()
		// Skip first 3 elements and limit to next 2?                                                    // Use skip(3).limit(2)
		// Find longest word in a sentence using Streams?                                                // Split + max(Comparator.comparing(String::length))
		// Compute Cartesian product of two lists?                                                       // Use flatMap and map
		// From list of students, find top 3 by score?                                                   // Use sorted + limit(3)
		// Group strings by their first character?                                                       // Use groupingBy(str -> str.charAt(0))
		// Concatenate strings in reverse order using reduce?                                            // Use reduce() with reverse order
		// Find median of a list of integers?                                                            // Sort + get middle element
		// Group employees by department and then by age?                                                // Nested groupingBy
		// Detect cycles in a list of parent-child relationships?                                        // Use graph traversal
		// Find word with most vowels in a list?                                                         // Use max with vowel count logic
		// Compute running sum of a list of integers?                                                    // Use reduce() or loop with accumulator
		// Generate first N numbers in Fibonacci sequence?                                               // Use Stream.iterate()
		// Find highest-paid employee in each department?                                                // Group by dept + max()
		// Group words by their length and sort each group alphabetically?                               // GroupingBy + sort values
		// Calculate product of all numbers in a list using reduce?                                      // Use reduce(1, (a, b) -> a * b)
		// Create sliding window of size 3 for a list?                                                   // Use IntStream.range() + subList
		// Detect all anagrams in a list of strings?                                                     // Group by sorted characters
		// Generate pyramid of numbers using Streams?                                                    // Use nested Stream.range()
		// Find max path sum in triangle of numbers using Streams?                                       // Reduce bottom-up approach
		// Find all non-repeating characters in a string?                                                // GroupingBy + filter count == 1
		// Generate all subsequences of a string?                                                        // Use recursion or Stream
		// Count frequency of each character in a string?                                                // (Duplicate) Use groupingBy + counting
		// Flatten list of lists into a single list?                                                     // (Duplicate) Use flatMap()
		// Identify all duplicate elements in a list?                                                    // Use groupingBy + filter
		// Convert map to list of “key=value” strings?                                                   // entrySet().map(e -> e.getKey() + "=" + e.getValue())
		// Verify if a list is sorted in ascending order?                                                // Use IntStream.range() to compare elements
		// Generate all contiguous subarrays of a list?                                                  // Use nested loops or IntStream ranges
		// Combine two lists into a map where one is keys, the other values?                             // Use IntStream.range() + Collectors.toMap()
		// Find all pairs of numbers from a list that add to a given sum?                                // Use nested filter or map
		// Generate list of random numbers using Stream?                                                 // Use Stream.generate(Math::random)
		// Find longest increasing subsequence in a list?                                                // Dynamic programming or custom logic
		// Sort list based on frequency of elements in descending order?                                 // GroupingBy + sort by value count
		// Convert list of strings to sentence case?                                                     // Capitalize first letter of each string
	}
}
