class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        return false;
        Map<Character, Integer> check = new HashMap<>();
        for(char c:s.toCharArray()){
            check.put(c,check.getOrDefault(c,0)+1);
        }
        for(char c:t.toCharArray()){
            if(check.getOrDefault(c,0)==0)
            return false;
            check.put(c,check.get(c)-1);
        }
        return true;
    }
}