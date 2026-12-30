class Solution {
    public int[] rearrangeArray(int[] nums) {
        int i = 0;
        int j = 1;
        int n = nums.length;
        int[] ans = new int[n];
        int k = 0;
        while(i<n && j < n){
            if(nums[k]>0){
                ans[i] = nums[k];
                i+=2;
            } else{
                ans[j] = nums[k];
                j+=2;
            }
            k++;
        }
        while(j<n){
            ans[j] = nums[k];
            k++;
            j+=2;
        }
        while(i<n){
            ans[i] = nums[k];
            k++;
            i+=2;
        }
        return ans;
    }
}