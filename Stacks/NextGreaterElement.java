package Stacks;

import java.util.Arrays;
import java.util.Stack;

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int [] result =new int [n];
        Arrays.fill(result,-1);
        Stack<Integer>st=new Stack<>();

        for(int i=2*n-1;i>=0;i--){
            int index=i%n;
            while(!st.isEmpty() && st.peek()<=nums[index]){
                st.pop();
            }

            if(!st.isEmpty() && st.peek()>nums[index]){
                result[index]=st.peek();
            }

            st.push(nums[index]);
        }

        return result;
    }
}