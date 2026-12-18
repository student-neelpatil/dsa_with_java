package Stacks;

import java.util.Stack;

class Solution {
    public int[] asteroidCollision(int[] asteriods) {
        Stack<Integer>st=new Stack<>();

        for(int i=0;i<asteriods.length;i++){
           if(st.isEmpty()){
            st.push(asteriods[i]);
           }else{
             if(st.peek()<0 && asteriods[i]>0){
                st.push(asteriods[i]);
             }else if(st.peek()>0 && asteriods[i]<0){
                 if(Math.abs(st.peek())==Math.abs(asteriods[i])){
                     st.pop();
                 }
                 else if(Math.abs(st.peek())>Math.abs(asteriods[i])){
                 }else{
                    while(!st.isEmpty() && st.peek()>0 && st.peek()<Math.abs(asteriods[i])){
                        st.pop();
                    }
                    if(st.isEmpty() || st.peek()<0){
                        st.push(asteriods[i]);
                    }else if(st.peek()==Math.abs(asteriods[i])){
                        st.pop();
                    }
                 }
             }else if(st.peek()>0 && asteriods[i]>0){
                st.push(asteriods[i]);
             }else if(st.peek()<0 && asteriods[i]<0){
                st.push(asteriods[i]);
             }
           }
        }
        
         int [] ans=new int[st.size()];
        
         for(int i=ans.length-1;i>=0;i--){
            ans[i]=st.peek();
            st.pop();
         }
         return ans;
    }
}
