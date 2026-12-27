import java.util.Arrays;
class Solution {
    public String solution(String s) {
        String[] sNum = s.split(" ");
        
        int[] num = new int[sNum.length];
        
        for(int i = 0; i < sNum.length; i++){
            num[i] = Integer.parseInt(sNum[i]);
        }
        
        Arrays.sort(num);
        
        return num[0]+" "+num[num.length -1];
    }
}