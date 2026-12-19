class Solution {
    public int[] solution(String[] park, String[] routes) {
        int h = -1;
        int w = -1;
        int maxH = park.length;
        int maxW = park[0].length();
        boolean flag = false;

        // 1. 시작점 'S' 찾기
        for (int i = 0; i < maxH; i++) {
            for (int j = 0; j < maxW; j++) {
                if (park[i].charAt(j) == 'S') {
                    h = i;
                    w = j;
                    flag = true;
                    break;
                }
            }
            if (flag) {
                break;
            }
        }

        // 2. routes 순회하며 이동
        for (int i = 0; i < routes.length; i++) {
            String[] split = routes[i].split(" ");
            String d = split[0];
            int s = Integer.parseInt(split[1]);

            if (canMove(d, park, w, h, s)) {
                if (d.equals("N")) h -= s;
                else if (d.equals("S")) h += s;
                else if (d.equals("W")) w -= s;
                else if (d.equals("E")) w += s;
            }
        }

        return new int[]{h, w};
    }

    // 3. 이동 경로에 공원 밖으로 나가거나 장애물('X')이 있는지 확인
    boolean canMove(String d, String[] park, int w, int h, int s) {
        
        int pw = w;
        int ph = h;
        
        for(int i = 1; i <= s; i++){
            
            if("E".equals(d)){
                pw = w + i;
                
                if(pw >= park[0].length()){
                    return false;
                }
                
                if(park[ph].charAt(pw) == 'X'){
                    return false;
                }
                
            }
            
            if("W".equals(d)){
                pw = w - i;
                
                if(pw < 0){
                    return false;
                }
                
                if(park[ph].charAt(pw)  == 'X'){
                    return false;
                }
                
            }
            
            if("N".equals(d)){
                ph = h - i;
                
                if (ph < 0) { // 여기 'f'를 'if'로 수정
                    return false;
                }
                
                if(park[ph].charAt(pw)  == 'X'){
                    return false;
                }
                
            }
            
            if("S".equals(d)){
                ph = h + i;
                
                if (ph >= park.length) { // < 0 에서 >= park.length 로 수정
                    return false;
                }
                
                if(park[ph].charAt(pw) == 'X'){
                    return false;
                }
                
            }
            
            
            
        }
        
        return true;
        
    }
}