package Arrays.TwoPointers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.*;

public class TwosumWithduplicates {

    public static HashMap<Integer,Integer>func(int []arr,int target){
       HashMap<Integer,Integer>mp=new HashMap<>();
      
        
       
        int i=0;
        int j=arr.length-1;
        int sum;

        while(i<j){
         sum=arr[i]+arr[j];
         if(sum==target){
             mp.put(i,j);

             i++;
             j--;

             while(arr[i]==arr[i-1]){
                i++;
             }
             while(arr[j]==arr[j+1]){
                j--;
             }
         }
         
        }

        return mp;

    }

    public static void main(String[] args) {
        int [] arr={1,1,1,2,2,3,3,3};
        int target=4;

        // func(arr,target).stream().toList();
        System.out.println(func(arr,target));

    }
}
