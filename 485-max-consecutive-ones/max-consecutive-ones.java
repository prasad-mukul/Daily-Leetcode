class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int c = 0;
        for(int i : nums){
            if(i == 1){
                c += 1;
                if(max<c){
                    max = c;
                } 
            }else{
                c = 0;
            }
        }
        return max;
    }
}