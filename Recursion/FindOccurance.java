package Recursion;

public class FindOccurance {
      
      public static  int occurance(int [] arr,int target,int count,int start ){
 
        if(start==arr.length){
            return count;
        }

        if(arr[start]==target){
            return occurance(arr, target, count+1,start+1);
            
        }
  else{
       return  occurance(arr,target,count,start+1);
     }

  }

  public static void main(String[] args) {
    int [] arr={2,7,9,2,3,2,6,7};

    System.out.println(occurance(arr,1,0,0));
  }
}
