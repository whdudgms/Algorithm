import java.util.Arrays;

class Solution {
    public int solution(int[] mats, String[][] park) {
        int rows = park.length;
        int cols = park[0].length;
        int maxL = 0;
        
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                
                if(!"-1".equals(park[i][j]))
                    continue;
                
                int size = 1;
                boolean canExpand = true;
                
                while(i + size < rows && j + size < cols && canExpand){
                    
                    for(int r = i; r <= i + size; r++){
                        if(!"-1".equals(park[r][j + size])){
                            canExpand = false;
                            break;
                        }
                    }
                    
                    if(canExpand){
                        for(int c = j; c <= j+ size; c++){
                            if(!"-1".equals(park[i + size][c])){
                                canExpand = false;
                                break;
                            }
                        }
                    }
                    
                    
                    if(canExpand){
                        size++;
                    }
                }
                
                maxL = Math.max(maxL, size);
            }
        }
        
        Arrays.sort(mats);
        int answer = -1;
        for(int mat : mats){
            if(mat <= maxL){
                answer = mat;
            }
        }
        
        return answer;
    }
}