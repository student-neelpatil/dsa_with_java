package Recursion;

public class binarySearchrecursive {
    
    public static int bfs(int[]arr,int start,int high,int target){
         
        if(start>high){
            return -1;
        }

        int mid=start+(high-start)/2;

        if(arr[mid]==target){
            return mid;
        }

        if(arr[mid]>target){
            return bfs(arr,start,mid-1,target);
        }
        else{
            return bfs(arr,mid+1,high,target);
        }
    }

    public static void main(String[] args) {
        int [] arr={2,5,7,8,9,11};
        int target=12;

        System.out.println("found index is ");
        System.out.println(bfs(arr, 0, arr.length-1, target));
    }
}
