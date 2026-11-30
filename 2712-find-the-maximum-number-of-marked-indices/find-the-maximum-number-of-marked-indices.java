class Solution {
    public int maxNumOfMarkedIndices(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int i = 0;
        int j = n / 2;
        int c = 0;
        while(i < n/2 && j<n){
            if(2 * nums[i] <= nums[j]){
                c+=2;
                i++;
                j++;
            }
            else{
                j++;
            }
        }
        return c;

    }
}