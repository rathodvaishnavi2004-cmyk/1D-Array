//Problem Statement :
//You are given an array of integers.
 //Write a Java program to count how many elements are greater than the first element of the array.

package ArrayChallenges;

import java.util.Scanner;

public class Challenge3 {
	public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        
        //Input
     	 int[] arr={10,12,5,20,8};
     	 int n=arr.length;
     	 int count=0;
     	 int ele=arr[0];
     	 
     	 //Logic
         for(int i=0;i<n;i++){   
         if(arr[i]>ele){
     	     count++;
     	   }
       }
       System.out.println(count);
     	        
        read.close();
    }

}
