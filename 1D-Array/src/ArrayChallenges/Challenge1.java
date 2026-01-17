//Problem Statement :
//You are given an array of integers representing daily profit and loss values.
//Write a Java program to count:

//Number of positive values
//Number of negative values
//Number of zero values

package ArrayChallenges;

import java.util.Scanner;

public class Challenge1 {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		 int[] arr={10,-5,0,20,-3,0};
	        int n=arr.length;
	        //Count for positive
	        int P=0;
	        //Count for negative
	        int N=0;
	        // count for zero
	        int Z=0;
	        for(int i=0;i<n;i++){
	            if(arr[i]>0){
	                P++;
	            }else if(arr[i]<0){
	                N++;
	            }else{
	                Z++;
	            }
	        }
         //Output
        System.out.println("Positive: " + P);
        System.out.println("Negative: " + N);
        System.out.println("Zero: " + Z);

        read.close();
	}

}

