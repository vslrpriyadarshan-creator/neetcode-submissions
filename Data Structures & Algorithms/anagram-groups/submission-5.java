class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> anagramGroup = new HashMap<>();

        for(String str: strs){
            int [] charFrequency = new int [26];
            for(int i = 0; i< str.length(); i++){
                charFrequency[ str.charAt(i) - 'a']++;
            }

            StringBuilder key = new StringBuilder();
            for(int val: charFrequency){
                key.append('#').append(val);
            }

            anagramGroup.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<> (anagramGroup.values());
    }
}
