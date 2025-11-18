package com.EvenOdd;

public class EvenOddTest {
	
	
	

	public static void main(String[] args) {
		int arr []= {12,17,27,63,98};
		int even =0;
		int odd =0;
		
		for ( int i =0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				even++;
			}else {
				odd++;
			}
		}
System.out.println(even +" : even count");
System.out.println(odd + " : odd count");
	}

}
