class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0;i<t.length();i++){
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i),0)+1);
        }
        int count = 0;
        int l = 0;
        int start = 0;
        int minLen = Integer.MAX_VALUE;;
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                if(map.get(c) > 0){
                    count++;
                }
                map.put(c, map.get(c) - 1);
            }
            while(count == t.length()){
                int len = i - l + 1;
                if(len  < minLen){
                    minLen = len;
                    start = l;
                }
                char ch2 = s.charAt(l);
                if(map.containsKey(ch2)){
                    map.put(ch2, map.get(ch2) + 1);
                    if(map.get(ch2) > 0){
                        count--;
                    }
                }
                l++;
            }
        }
        if(minLen  == Integer.MAX_VALUE) return "";
        return s.substring(start, start + minLen);
    }
}