class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen = new HashMap<>();
        int[] result = new int [2];

        for(int i = 0; i< nums.length; i++){
            int remainder = target - nums[i];

            if(seen.containsKey(remainder)){
                result[0] = seen.get(remainder);
                result[1]= i;
                return result;
            }
            seen.put(nums[i],i);

        }

        return result;
    }
}
