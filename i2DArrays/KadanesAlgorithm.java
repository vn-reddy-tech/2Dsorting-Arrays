package i2DArrays;

public class KadanesAlgorithm {
	public static void main(String[] args) {
		int array[] = {1,-6,9,-8,67};
		
		int currentSum = 0;
		int max = Integer.MIN_VALUE;
		
		for(int i = 0; i < array.length;i++) {
			currentSum += array[i];
			
			if(currentSum < 0) {
				currentSum = 0;
			}
			
			if(currentSum > 0) {
				max = currentSum;
			}
			
			
		}
		
		System.out.println("Maximum subArrays: " + max);
	}

}
