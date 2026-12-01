class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int c = 0;
        int pre = 0;
        for(int val : nums){
            pre += val;
            if(map.containsKey(pre - k)){
                c += map.get(pre - k);
            }
            map.put(pre, map.getOrDefault(pre, 0)+1);

        }
        return c;
    }
}