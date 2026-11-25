class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length())
            return false;

        Map<Character, Integer> ch = new HashMap<>();

        for(int i = 0; i<s.length();i++){
            if(ch.containsKey(s.charAt(i))){ 
                ch.put(s.charAt(i), ch.get(s.charAt(i))+1);
                }
                
            else {
            ch.put(s.charAt(i), 1);}
                
                
            if(ch.containsKey(t.charAt(i))){
            ch.put(t.charAt(i), ch.get(t.charAt(i))-1);}
                
            else {
                ch.put(t.charAt(i), -1);
            }
                
        }

        for(Map.Entry<Character, Integer> entry : ch.entrySet()){
            if(entry.getValue() != 0)
                return false;
        }
        return true;
    }
}
