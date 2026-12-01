package Recursion;

public class Reversearray {
   

   static  void reverseArray(int[] arr,int i ,int j){

        if(i>=j){
            return;
        }

        int temp=arr[j];
        arr[j]=arr[i];
        arr[i]=temp;
        reverseArray(arr, i+1, j-1);
    }

   static void display(int []arr){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }

    static boolean isPalindrome(int [] arr){
        int start=0;
        int end=arr.length-1;
        boolean checked=true;

        while (start<end) { 
          if(arr[start]==arr[end]){
            checked=true;
            start++;
            end--;
          }  else{
            checked=false;
            start++;
            end--;
          }
        }
       return checked;
    }

    public static void main(String[] args) {
        int [] arr={1,2,3,2,1};
        display(arr);
        reverseArray(arr,0, arr.length-1);
        display(arr);
       boolean palindromecheck=isPalindrome(arr);
       System.out.println(palindromecheck);
        
    }
}
