class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        return false;
        int[] characters = new int[26];
        for(char c:s.toCharArray()){
            characters[c-97]++;
        }
        for(char c:t.toCharArray()){
            if(characters[c-97]==0)
            return false;
            characters[c-97]--;
        }
        return true;
    }
}