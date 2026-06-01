package com.Arrays;
import java.util.Arrays;
public class IndexOutofBoundError {
	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		System.out.print("Actual Array: ");
		for(int num:arr) {
			System.out.print(num);
		}
		System.out.println();
		System.out.println("If I try to print element at index 5 , which doesn't exists it will give me 'Index out of Bound Error'");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[5]);
		}
		
	}

}
