package com.Arrays;
import java.util.ArrayList;
public class ArrayListMethods {
	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<>();
		//add(ele) -O(1)--used to add element in the list--
		list.add(20);
		list.add(50);
		list.add(70);
		list.add(90);
		list.add(120);
		list.add(150);
		System.out.println("Elements of the List:" +list);
		//add(index,ele)-O(n)--used to add element at particular index--
		list.add(1,56);
		System.out.println("add(index,ele):" +list);
		//set(index,ele)-O(n)--used to update element at specified index--
		list.set(4,89);
		System.out.println("set(index,ele):" +list);
		//get(index)-O(1)--used to return value of the index given--
		list.get(3);
		System.out.println("get(index):" +list);
		//contains(ele)-O(n)--used to check element in the list--
		list.contains(453);
		System.out.println("contains(ele):" +list);
		//remove(index)-O(n)--used to remove the value of the index--
		list.remove(5);
		System.out.println("remove(index):" +list);
		//remove(ele)-O(n)--used to remove the value directly--
		list.remove(89);
		System.out.println("remove(index):" +list);
		//indexof(ele)-O(n)--used to get index of an element
		list.indexOf(50);
		System.out.println("indexof(ele):" +list);
		//size()--used to return the size of the list--
		System.out.println("size()" +	list.size());
		
		
		
	}

}
