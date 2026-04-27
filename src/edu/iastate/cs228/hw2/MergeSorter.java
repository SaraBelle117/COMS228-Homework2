package edu.iastate.cs228.hw2;

/**
 * @author  Sara Theriault
 * 
 * This class implements the mergesort algorithm.   
 *
 */

public class MergeSorter extends AbstractSorter {
	// Other private instance variables if needed
	
	/** 
	 * Constructor takes an array of points.  It invokes the superclass constructor, and also 
	 * set the instance variables algorithm in the superclass.
	 *  
	 * @param pts   input array of integers
	 */
	public MergeSorter(Point[] pts) 
	{
		super(pts);
		algorithm = "Merge sort";
	}


	/**
	 * Perform mergesort on the array points[] of the parent class AbstractSorter. 
	 * 
	 */
	@Override 
	public void sort()
	{
		mergeSortRec(points); 
	}

	
	/**
	 * This is a recursive method that carries out mergesort on an array pts[] of points. One 
	 * way is to make copies of the two halves of pts[], recursively call mergeSort on them, 
	 * and merge the two sorted subarrays into pts[].   
	 * 
	 * @param pts	point array 
	 */
	private void mergeSortRec(Point[] pts)
	{
		if(pts.length == 1) {
			return;
		}
		Point[] left = new Point[(pts.length/2)];
		Point[] right = new Point[pts.length - (pts.length/2)];
		//copying contents to left array
		for(int i = 0; i < left.length; i++) {
			left[i] = pts[i];
		}
		//copying contents to right array
		for(int i = 0; i < right.length; i++) {
			right[i] = pts[left.length + i];
		}
		mergeSortRec(right);
		mergeSortRec(left);
		merge(pts, right, left);
	}
	
	/**
	 * @author Sara Theriault
	 * Merge method for merge sort
	 * @param arr pts, arr right sub-array, and arr left sub-array 
	 * (ALL of type Point)
	 * copies sorted contents back into pts array
	 * @return (no return value)
	 */
	private void merge(Point[] pts, Point[] r, Point[] l) {
		//current r index
		int rIndex = 0; 
		//current l index
		int lIndex = 0;
		//current pts index
		int ptsIndex = 0; 
		while(rIndex < r.length && lIndex < l.length) {
			//if point in Left < point in Right arr
			if(pointComparator.compare(l[lIndex], r[rIndex]) < 0) {
				pts[ptsIndex] = l[lIndex];
				lIndex++;
			}
			else {
				pts[ptsIndex] = r[rIndex];
				rIndex++;
			}
			//moving on to next index of pts
			ptsIndex++;
		}
		//copies the remaining points back into pts array
		while(lIndex < l.length) {
			pts[ptsIndex] = l[lIndex];
			ptsIndex++;
			lIndex++;
		}
		while(rIndex < r.length) {
			pts[ptsIndex] = r[rIndex];
			ptsIndex++;
			rIndex++;
		}
	}

	
	// Other private methods if needed ...

}
