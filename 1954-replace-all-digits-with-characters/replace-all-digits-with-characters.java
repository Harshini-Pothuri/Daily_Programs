class Solution {
    public String replaceDigits(String s) {
        String output="";
      for(int i=0;i<s.length();i++)
      {
        if(Character.isDigit(s.charAt(i)))
        {
          char ch=s.charAt(i-1);
          output += (char)('a'+(ch-'a' + s.charAt(i) - '0')%26);
        }
        else
        {
          char ch=s.charAt(i);
          output+=String.valueOf(ch);
        }
      }
      return output;
    }
}