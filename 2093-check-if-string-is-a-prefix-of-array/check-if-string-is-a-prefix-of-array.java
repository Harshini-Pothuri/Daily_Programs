class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str="";
        for(String word:words)
        {
            str+=word;
            if(s.equals(str)) return true;
            if(str.length()>s.length()) return false;
        }
        return false;
    }
}