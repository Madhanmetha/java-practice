package search;

import java.util.*;

public class KokoBanana {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	class Solution {
	    public int minEatingSpeed(int[] piles, int h) {
	        int start = 1;
	        int end=Arrays.stream(piles).max().getAsInt();
	        int mid=0;

	        while(start<=end){
	            mid=start+(end-start)/2;

	             long hours=0;
	            for(int pile:piles){
	                // if(i<=mid) hours++;
	                 hours += (pile+mid-1) / mid;
	            }
	            // if(hours == h) return mid;
	            if(hours > h) start=mid+1;
	            else end=mid-1;
	        }return start;
	    }
	}

}
