class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxlength=0;
        int count=0;
        for(int num:nums){
            if(num==1){
                count++;
                maxlength=Math.max(maxlength,count);
            }
            else{
                count=0;
            }
        }
        return maxlength;
    }
}