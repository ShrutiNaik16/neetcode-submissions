class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> valueMap = new HashMap<>();

        for(int i=0; i< nums.length; i++){
            valueMap.put(nums[i], i);
        }   

        for(int i = 0; i<nums.length; i++){
            if(valueMap.containsKey(target - nums[i])){
                System.out.println(target - nums[i]);
                int j = valueMap.get(target-nums[i]);
                if(i != j)
                    return (i < j) ? new int[]{i,j} : new int[]{j,i};
            }
        }
        return new int[] {0,0};
     }
}
