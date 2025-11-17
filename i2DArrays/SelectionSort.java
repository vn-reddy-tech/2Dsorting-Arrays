package i2DArrays;

public class SelectionSort {
	
	public static void main(String[] args) {
		int array[] = {5,4,1,3,2};
		
		for(int i = 0; i < array.length; i++) {
			int minPos = i;
			
			for(int j = i + 1; j < array.length; j++) {
				if(array[j] < array[minPos]) {
					minPos = j;
				}
			}
			
			int temp = array[i];
			array[i] = array[minPos];
			array[minPos] = temp;
		}
		
		for(int i = 0; i < array.length; i++) {
			System.out.println(array[i] + " ");
		}
		
		
	}

}
