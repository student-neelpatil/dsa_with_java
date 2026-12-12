package Arrays.TwoPointers;

class MoveZeros {
    public void moveZeroes(int[] nums) {
        int slow=0;
        int fast;

        for(fast=0;fast<nums.length;fast++){
            if(nums[fast]!=0){
                int temp=nums[slow];
                nums[slow]=nums[fast];
                nums[fast]=temp;
                slow++;
            }

        }


    }
}

