class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        Queue<String> q = new ArrayDeque<>();
        Set<String> dictionary = new HashSet<>(wordList);
        int level = 0;

        if(!dictionary.contains(endWord)) return 0;

        q.offer(beginWord);
        dictionary.remove(beginWord);

        while(!q.isEmpty()){

            int size = q.size();

            level++;

            for(int i = 0; i<size; i++){

                String current = q.poll();

                StringBuffer sb = new StringBuffer(current);

                for(int j = 0; j<sb.length(); j++){

                    char currentChar = sb.charAt(j);

                    for(char ch = 'a'; ch<= 'z'; ch++){
                        if(ch == currentChar) continue;
                        sb.setCharAt(j, ch);
                        String newWord = sb.toString();
                        if(dictionary.contains(newWord)){
                            if(newWord.equals(endWord)){
                                return level+1;
                            }
                            q.offer(newWord);
                            dictionary.remove(newWord);
                        }
                    }
                    sb.setCharAt(j, currentChar);
                }
            }

        }

        return 0;
        
    }
}
