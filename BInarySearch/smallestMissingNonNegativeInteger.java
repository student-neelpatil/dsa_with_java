package BInarySearch;

public class smallestMissingNonNegativeInteger {

    public static int smallestMissingInteger(int[] nums) {
        // WRITE YOUR BRILLIANT CODE HERE

        int ans=0;
        int hi=nums.length-1;
        int lo=0;


        if(nums[0]!=0){
            return 0;
        }
        

        while(lo<=hi){
            int mid=hi+lo/2;

            if(nums[mid]==mid){
                //go on right
                lo=mid+1;
                
            }
            else{
                ans=mid;
                hi=mid-1;
            }

            
        }

        return ans;
   
    }

    public static void main(String[] args) {
        int [] nums={0,1,2,6,9,11,15};
        System.out.println(smallestMissingInteger(nums));
    }
}
    

