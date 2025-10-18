/**
 * @author Ryan Hoefer
 */
package edu.iastate.cs2280.hw2;

public class MergeSorter extends AbstractSorter {

	protected MergeSorter(Student[] students) throws IllegalArgumentException {
		super(students);
		this.algorithm = "MergeSort";
	}

	@Override
	public void sort() {
		mergeSort(this.students);
		
	}
	public void mergeSort(Student[] studentsArr) {
		int length = studentsArr.length;
		if (length <= 1) return;//base case
			int mid = length / 2;
			Student[] leftArray = new Student[mid];
			Student[] rightArray = new Student[length -mid];
			int j  = 0;
			for(int i = 0; i < length; i ++) {
				//copy left and right elements into their subarrays
				if(i < mid) {
					leftArray[i] = studentsArr[i];
				}else {
					rightArray[j] = studentsArr[i];
					j++;
				}
			}
			
			mergeSort(leftArray);
			mergeSort(rightArray);
			
			mergeHelper(studentsArr, leftArray, rightArray);
			
		
	}
	/**
	 * merges the sorted arrays back to one single array
	 * @param studentsArr the destination array
	 * @param leftArray the first sorted array
	 * @param rightArray the second sorted array
	 */
	private void mergeHelper(Student[] studentsArr, Student[] leftArray, Student[] rightArray) {
		int leftArrayLength = leftArray.length;
		int rightArrayLength = rightArray.length;
		int s = 0,l = 0,r = 0; //indicies of origonal array, leftarray and right array respectively
		
		//while the indicies are less than the sizes of the arrays
		while(l < leftArrayLength && r < rightArrayLength) {
			//rebuild the list base on whatever one fits the criteria
			if(this.studentComparator.compare(leftArray[l], rightArray[r]) <= 0) {
				studentsArr[s] = leftArray[l];
				s++;
				l++;
				
			} else {
				studentsArr[s] = rightArray[r];
				s++;
				r++;
				
			}
		}
		//copy remaining elements, they are greater than all elements already put in the arrays
			while(l < leftArrayLength) {
				studentsArr[s] = leftArray[l];
				s++;
				l++;
			}
			//these must be greater than the elements than everything already added
			while(r < rightArrayLength) {
				studentsArr[s] = rightArray[r];
				s++;
				r++;
			}
		
		
	}
		
	
	

}
