#include<iostream>
using namespace std; 

int binarySearch(int arr[],int start,int end,int target){
   if(start>end){
     return -1;
   }
   else{

       int mid=end+start/2;
    
       if(target==arr[mid]){
            return mid;
        }
        else if(target>arr[mid]){
           return  binarySearch(arr,mid+1,end,target);
        }
        else{
           return  binarySearch(arr,start,mid-1,target);
        }
    }



}

int main(){
    int arr[]={2,4,8,10,23,34,35,56};
    int result=binarySearch(arr,0,7,23);
    cout<<result;
}