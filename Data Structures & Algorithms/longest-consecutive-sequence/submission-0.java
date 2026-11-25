class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();
        int length = 0;
        for(int num : nums){
            set.add(num);
        }

        for(int num: nums){
            if(!set.contains(num - 1)){
                int len = 0;
                while(set.contains(num++)){
                    len++;
                }
                if(length < len){
                    length = len;
                }
            }
        }
        
        return length;
    }
}
