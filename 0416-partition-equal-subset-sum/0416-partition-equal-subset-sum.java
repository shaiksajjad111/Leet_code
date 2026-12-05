class Solution {
    public boolean canPartition(int[] nums) {
        int tot = Arrays.stream(nums).sum();
        if(tot%2!=0){
            return false;
        }
        int target=tot/2;
        boolean res[]=new boolean[target+1];
        res[0]=true;
        for(int num:nums){
        for(int j=target;j>=num;j--){
            res[j]=res[j]||res[j-num];
        }
        }
        return res[target];
    }
}