class Solution {
    public int firstUniqChar(String s) {
        Map<Character,Integer> uniqueMap = new HashMap<>();
        
        for(int i =0; i< s.length(); i++){
            char c = s.charAt(i);

            if(!uniqueMap.containsKey(c)){
                uniqueMap.put(c,i);
            }
            else{
                uniqueMap.put(c,Integer.MAX_VALUE);
            }
        }
        int min = Integer.MAX_VALUE;
        for(int index : uniqueMap.values()){
            min = Math.min(min,index);
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }
}