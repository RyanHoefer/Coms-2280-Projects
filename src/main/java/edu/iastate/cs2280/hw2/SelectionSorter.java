/**
 * @author Ryan Hoefer
 */

package edu.iastate.cs2280.hw2;

public class SelectionSorter extends AbstractSorter {

	protected SelectionSorter(Student[] students) throws IllegalArgumentException {
		super(students);
		this.algorithm = "SelectionSort";
	}

	@Override
	public void sort() {
		int length = this.students.length;
		for(int i = 0; i < length - 1; i++) {
			int minIndex = i;
			for(int j = i+1; j < length; j++) {
				if(this.studentComparator.compare(students[j], students[minIndex]) == -1) {
					minIndex = j;
				}
			}
			this.swap(i, minIndex);
		}
		
	}

}
