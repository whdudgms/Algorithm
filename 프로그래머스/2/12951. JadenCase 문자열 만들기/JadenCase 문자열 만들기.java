class Solution {
    public String solution(String s) {
        String answer = "";
        
        StringBuilder sb = new StringBuilder();
        
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            
            if(i == 0 && c >= 'a' && c <= 'z'){
               c = (char)(c - 32);
            }
            if(i > 0 && s.charAt(i - 1) == ' ' && c >= 'a' && c <= 'z'){
                c = (char)(c - 32);
            }
            if(i > 0 && s.charAt(i - 1) != ' ' && c >= 'A' && c <= 'Z'){
                c = (char)(c + 32);
            }
            sb.append(c);
        }
        return sb.toString();
    }
}