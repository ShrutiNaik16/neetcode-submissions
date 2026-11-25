class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] suffix = new int[nums.length];
        int[] prefix = new int [nums.length];
        int[] result = new int[nums.length];

        for (int i =0,j=nums.length -1 ; i<nums.length ; i++,j--){
            if(i-1 <0){
                prefix[i] = 1;
                suffix[j] = 1;
                
            } else {
                prefix[i] = prefix[i-1] * nums[i-1];
                suffix[j] = suffix[j+1] * nums[j+1];
                
            }
        }

        for (int i = 0; i< nums.length;i++){
            result[i] = prefix[i] * suffix[i];
        }

        return result;
        
    }
}  
