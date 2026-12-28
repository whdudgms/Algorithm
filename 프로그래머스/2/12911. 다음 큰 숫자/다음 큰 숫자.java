class Solution {
    public int solution(int n) {
        int count = bitCount(n);
        
        int answer = n + 1;
        
        while(true){
            if(count == bitCount(answer)){
                break;
            }
            answer++;
        }
        return answer;
    }
    
    public int bitCount(int n){
        
        int count = 0;
        while(n > 0){
            if(1 == n % 2)
                count++;
            
            n /= 2;
        }
        return count;
        
    }
}