class Solution {
     public int solution(String num_str) {
        int answer = 0;

        for(int i = 0; num_str.length() > i; i++){
            answer += Integer.parseInt(num_str.charAt(i) +"");
        }

        return answer;
    }

}