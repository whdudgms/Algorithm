class Solution {
    public int[] solution(String s) {
        
        
        int deZero = 0;
        int count = 0;
        
        String ss = s;
        
        while(!"1".equals(ss)){
            
            
            for(int i = 0; i <  ss.length(); i++){
                if(ss.charAt(i) == '0'){
                    deZero++;  
                }
            }
            
           ss = ss.replaceAll("0", "");
            
            // 2진수 변환 
            int num = ss.length();
            String str = "";
            
            while(num > 0){
                str =  (num % 2 ) + str;
                num = num / 2;
            }
            ss = str;
            count++;
            
        }
        
        
        return new int[]{count, deZero};
    }
}