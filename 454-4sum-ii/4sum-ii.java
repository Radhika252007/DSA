class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums1.length;
        int m = nums2.length;
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                int sum = nums1[i] + nums2[j];
                map.put(sum, map.getOrDefault(sum,0)+1);
            }
        }
        m = nums3.length;
        n = nums4.length;
        int c = 0;
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                int sum = nums3[i] + nums4[j];
                if(map.containsKey(-sum)){
                    c += map.get(-sum);
                }
            }
        }
        return c;
    }
}