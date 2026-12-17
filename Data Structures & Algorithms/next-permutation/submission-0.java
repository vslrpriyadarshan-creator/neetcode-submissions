class Solution {
    public void nextPermutation(int[] nums) {
        int length = nums.length;
        int i = length-2;
        while(i >=0 && nums[i] >= nums[i+1]){
            i--;
        }
        if( i >= 0){

            int j = length - 1;

            while(nums[j] <= nums[i]){
                j--;
            }
            swap(nums,i,j);
        }        
            int l = i+1;
            int r = length-1;
            while(l<r){
                swap(nums,l++,r--);
            }
        
    }

    public void swap(int[] nums, int from , int to){

        int temp = nums[from];
        nums[from] = nums[to];
        nums[to] = temp;
    }
}