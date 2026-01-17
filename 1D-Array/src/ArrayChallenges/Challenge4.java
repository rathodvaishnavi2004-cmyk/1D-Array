//Problem Statement
//An array is said to be a palindrome if it reads the same from left to right and right to left.
//Write a Java program to check whether the given array is a palindrome.

package ArrayChallenges;

import java.util.Scanner;

public class Challenge4 {
	  public static void main(String[] args) {
		  Scanner read = new Scanner(System.in);
		  
		    //Input
	        int[] arr={1,2,3,2,1};
	        int n=arr.length;
	        int a=0;
	        int b=n-1;
	        
	        //Logic
	        boolean g=false;
	        while(a<b){
	            if(arr[a]!=arr[b]){
	                g=true;
	                break;
	            }
	            a++;
	            b--;
	        }
	        if(g==false){
	        	//Output
	             System.out.println("Yes");
	        }
	        else{
	             System.out.println("No");
	        }
	       read.close();
	    }
	}


