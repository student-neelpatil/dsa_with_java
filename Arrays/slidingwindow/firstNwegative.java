package Arrays.slidingwindow;

import java.util.ArrayList;
import java.util.List;

class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        List<Integer>result=new ArrayList<>();
        
        int n=arr.length;
        
       boolean neg=false;
        
        for(int i=0;i<k;i++){
            if(arr[i]<0){
                result.add(arr[i]);
                neg=true;
                break;
            }
        }
        
        if(!neg){
            result.add(0);
            
            
        }
        
        int left=1;
        int right=k;
        
        
        while(right<n){
            
           neg = false;
           
          for (int i = left; i <= right; i++) {
             if (arr[i] < 0) {
                 result.add(arr[i]);
                 neg = true;
                 break;
            }
         }
          if (!neg) {
            result.add(0);
         }
         
            
            left++;
            right++;
        }
        
        return result;
        
        
    }
}