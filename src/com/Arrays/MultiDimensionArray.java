package com.Arrays;
import java.util.Arrays;
public class MultiDimensionArray {
	public static void main(String[] args) {
		int[][] arr= {{1,2,3},{4,5,6},{7,8,9}};
		System.out.println("Example of 2D Array of size 3x3 :");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j] +" ");			
			}
			System.out.println();
		}
		//we can use enhanced for loop in place of above for loop
		//for(int[] a:arr) {
			//System.out.println(Arrays.toString(a));
		//}
	}
}
