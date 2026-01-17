//Problem Statement
//Given an array of integers, check whether all elements are unique.
//If any element repeats, print NO, otherwise print YES.

package ArrayChallenges;

import java.util.HashSet;
import java.util.Scanner;

public class Challenge2 {
	public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        //Input
        int[] arr={3,6,1,9,4};
        HashSet<Integer> hs=new HashSet<>();
        boolean duplicate=false;
        
        //Logic
        for(int x : arr){
            if(hs.contains(x)){
                duplicate =true;
                break;
            }
            hs.add(x);
        }
        if(duplicate==false){
        	
        //Output
        System.out.println(" Yes");
        }else{
            System.out.println("No");
           }
        read.close();
	}
}

