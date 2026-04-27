package edu.iastate.cs228.hw2;

/**
 *  
 * @author Sara Theriault
 *
 */

/**
 * 
 * This class executes four sorting algorithms: selection sort, insertion sort, mergesort, and
 * quicksort, over randomly generated integers as well integers from a file input. It compares the 
 * execution times of these algorithms on the same input. 
 *
 */

import java.io.FileNotFoundException;
import java.util.Scanner; 
import java.util.Random; 


public class CompareSorters 
{
	/**
	 * Repeatedly take integer sequences either randomly generated or read from files. 
	 * Use them as coordinates to construct points.  Scan these points with respect to their 
	 * median coordinate point four times, each time using a different sorting algorithm.  
	 * 
	 * @param args
	 **/
	public static void main(String[] args) throws FileNotFoundException
	{	
		PointScanner[] scanners = new PointScanner[4]; 
		Scanner scnr = new Scanner(System.in);
		int trial = 1;
		int input = 0;
		Point[] points = null;
		System.out.println("Performances of Four Sorting Algorithms in Point Scanning");
		System.out.println("keys: 1 (random integers) 2 (file input) 3 (exit)");
		do {
			System.out.print("\nTrial " + trial + ": ");
			input = scnr.nextInt();
			
			//input == 1: generate random integers 
			if(input == 1) {
				System.out.print("Enter number of random points: ");
				int randPts = scnr.nextInt();
				points = generateRandomPoints(randPts, new Random());
				scanners[0] = new PointScanner(points, Algorithm.SelectionSort);
				scanners[1] = new PointScanner(points, Algorithm.InsertionSort);
				scanners[2] = new PointScanner(points, Algorithm.MergeSort);
				scanners[3] = new PointScanner(points, Algorithm.QuickSort);
			}
			//input == 2: generate points from a file
			else if(input == 2) {
				System.out.println("Points from a file");
				System.out.print("File name: ");
				String fileName = scnr.next();
				scanners[0] = new PointScanner(fileName, Algorithm.SelectionSort);
				scanners[1] = new PointScanner(fileName, Algorithm.InsertionSort);
				scanners[2] = new PointScanner(fileName, Algorithm.MergeSort);
				scanners[3] = new PointScanner(fileName, Algorithm.QuickSort);
				
			}
			
			//output results
			System.out.println("\n\nAlgorithm  size time (ns)");
			System.out.println("----------------------------------");
			for(int i = 0; i < scanners.length; i++) {
				scanners[i].scan();
				scanners[i].writeMCPToFile();
				System.out.println(scanners[i].stats());
			}
			System.out.println("----------------------------------");
			//increment trial, moving on to the next
			trial++;
		//do while loop will exit if/when user enters "3" as input	
		}while(input!=3);
		
		System.out.println("\nUser pressed '3' -- end of program.\n");
		scnr.close();
		
	}
	
	
	/**
	 * This method generates a given number of random points.
	 * The coordinates of these points are pseudo-random numbers within the range 
	 * [-50,50] � [-50,50]. Please refer to Section 3 on how such points can be generated.
	 * 
	 * Ought to be private. Made public for testing. 
	 * 
	 * @param numPts  	number of points
	 * @param rand      Random object to allow seeding of the random number generator
	 * @throws IllegalArgumentException if numPts < 1
	 */
	public static Point[] generateRandomPoints(int numPts, Random rand) throws IllegalArgumentException
	{ 
		if(numPts < 1) {
			throw new IllegalArgumentException();
		}
		Point[] points = new Point[numPts];
		for(int i = 0; i < points.length; i++) {
			points[i] = new Point(rand.nextInt(101) - 50, rand.nextInt(101) - 50);
		}
		return points;
	}
	
}
