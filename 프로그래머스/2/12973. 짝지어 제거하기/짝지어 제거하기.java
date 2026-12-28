class Solution {
    public int solution(String s) {
        // StringBuilder를 스택처럼 사용
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int len = sb.length();
            
            if (len > 0 && sb.charAt(len - 1) == c) {
                sb.deleteCharAt(len - 1); // pop
            } else {
                sb.append(c); // push
            }
        }

        return sb.length() == 0 ? 1 : 0;
    }
}