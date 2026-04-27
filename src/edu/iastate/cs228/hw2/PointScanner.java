package edu.iastate.cs228.hw2;

/**
 * 
 * @author Sara Theriault
 *
 */

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.io.File;
import java.util.Scanner;


/**
 * 
 * This class sorts all the points in an array of 2D points to determine a reference point whose x and y 
 * coordinates are respectively the medians of the x and y coordinates of the original points. 
 * 
 * It records the employed sorting algorithm as well as the sorting time for comparison. 
 *
 */
public class PointScanner  
{
	private Point[] points; 
	
	private Point medianCoordinatePoint;  // point whose x and y coordinates are respectively the medians of 
	                                      // the x coordinates and y coordinates of those points in the array points[].
	private Algorithm sortingAlgorithm;    
	
	protected long scanTime; 	       // execution time in nanoseconds. 
	
	/**
	 * This constructor accepts an array of points and one of the four sorting algorithms as input. Copy 
	 * the points into the array points[].
	 * 
	 * @param  pts  input array of points 
	 * @throws IllegalArgumentException if pts == null or pts.length == 0.
	 */
	public PointScanner(Point[] pts, Algorithm algo) throws IllegalArgumentException
	{
		if(pts == null || pts.length == 0) {
			throw new IllegalArgumentException();
		}
		
		points = new Point[pts.length];
		for(int i = 0; i < pts.length; i++) {
			points[i] = pts[i];
		}
		sortingAlgorithm = algo;	
	}

	
	/**
	 * This constructor reads points from a file. 
	 * 
	 * @param  inputFileName
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException   if the input file contains an odd number of integers
	 */
	protected PointScanner(String inputFileName, Algorithm algo) throws FileNotFoundException, InputMismatchException
	{
		sortingAlgorithm = algo;
		
		try {
			File file = new File(inputFileName);
			Scanner scnrTest = new Scanner(file);
			//counting number of points to make sure there are an even # of points
			int numPoints = 0;
			while(scnrTest.hasNextLine()) {
				scnrTest.nextInt();
				numPoints++;
			}
			//if number of points is odd, throws exception
			if(numPoints % 2 != 0) {
				scnrTest.close();
				throw new InputMismatchException();
			}
			//each point has values of x & y
			numPoints/=2;
			Scanner scnr = new Scanner(file);
			points = new Point[numPoints];
			for(int i = 0; i < numPoints; i++) {
				points[i] = new Point(scnr.nextInt(),scnr.nextInt());
			}
			scnrTest.close();
			scnr.close();
		
		} catch(FileNotFoundException exce) {
		System.out.println("Invalid file name. " + exce.getMessage());
		}
		
	}

	
	/**
	 * Carry out two rounds of sorting using the algorithm designated by sortingAlgorithm as follows:  
	 *    
	 *     a) Sort points[] by the x-coordinate to get the median x-coordinate. 
	 *     b) Sort points[] again by the y-coordinate to get the median y-coordinate.
	 *     c) Construct medianCoordinatePoint using the obtained median x- and y-coordinates.     
	 *  
	 * Based on the value of sortingAlgorithm, create an object of SelectionSorter, InsertionSorter, MergeSorter,
	 * or QuickSorter to carry out sorting.       
	 * @param algo
	 * @return
	 */
	public void scan()
	{
		AbstractSorter aSorter = null; 
		
		switch(sortingAlgorithm) {
		case SelectionSort:
			aSorter = new SelectionSorter(points);
			break;
		case InsertionSort:
			aSorter = new InsertionSorter(points);
			break;
		case MergeSort:
			aSorter = new MergeSorter(points);
			break;
		case QuickSort:
			aSorter = new QuickSorter(points);
			break;
			
		}
		
		Point midX, midY;
		int x, y;
		//start x timer
		long xStart = System.nanoTime();
		//sorting x points
		aSorter.setComparator(0);
		aSorter.sort();
		midX = aSorter.getMedian();
		x = midX.getX();
		//end x timer, store total time in execution to xTime
		long xTime = System.nanoTime() - xStart;
		//start y timer
		long yStart = System.nanoTime();
		//sorting y points
		aSorter.setComparator(1);
		aSorter.sort();
		midY = aSorter.getMedian();
		y = midY.getY();
		//end y timer, store total time in exectution to yTime
		long yTime = System.nanoTime() - yStart;
		
		//setting the MDP
		medianCoordinatePoint = new Point(x, y);
		//setting scanTime
		scanTime = xTime + yTime;
		
	}
	
	
	/**
	 * Outputs performance statistics in the format: 
	 * 
	 * <sorting algorithm> <size>  <time>
	 * 
	 * For instance, 
	 * 
	 * selection sort   1000	  9200867
	 * 
	 * Use the spacing in the sample run in Section 2 of the project description. 
	 */
	public String stats()
	{
		return String.format("%-15s %4d %-8d", sortingAlgorithm, points.length, scanTime);
	}
	
	
	/**
	 * Write MCP after a call to scan(),  in the format "MCP: (x, y)"   The x and
	 *  y coordinates of the point are displayed on the same line with exactly one 
	 *  blank space in between. 
	 */
	@Override
	public String toString()
	{
		return "MCP: (" + medianCoordinatePoint.getX() + ", " + medianCoordinatePoint.getY() + ")";
	}

	
	/**
	 *  
	 * This method, called after scanning, writes point data into a file by outputFileName. The format 
	 * of data in the file is the same as printed out from toString().  The file can help you verify 
	 * the full correctness of a sorting result and debug the underlying algorithm. 
	 * 
	 * @throws FileNotFoundException
	 */
	public void writeMCPToFile() throws FileNotFoundException
	{
		File file = new File(getOutputFileName());
		PrintWriter pw = new PrintWriter(file);
		pw.write(this.toString());
		pw.close();
	}	
	
	/**
	 * @author Sara Theriault
	 * Helper method for setting output file name, used in write MCPToFile()
	 * @param no paramaters
	 * @return String with outputfile name of specified sorting algorithm
	 */
	private String getOutputFileName() {
		switch(sortingAlgorithm) {
		case SelectionSort: return "SelectionSort.txt";
		case InsertionSort: return "InsertionSort.txt";
		case QuickSort: return "QuickSort.txt";
		case MergeSort: return "MergeSort.txt";
		default: return null;
		}
	}

	

		
}
