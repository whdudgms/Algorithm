class Solution {
    public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
        String answer = "";
        
        // pos 가지고 숫자로만 바꾼다.
        // veideo_len가지고 숫자로 바꾼다.
        int pos_num = getNumFromTime(pos);
        int video_len_num = getNumFromTime(video_len);
        int op_start_num = getNumFromTime(op_start);
        int op_end_num = getNumFromTime(op_end);
        
        
        // 오프닝 건너뛰기
        pos_num = getJumpOp(pos_num, op_start_num, op_end_num);
        
        // 명령어 수행 
        for(int i = 0; i <  commands.length; i++){
            if("next".equals(commands[i])){
                pos_num = getNext(pos_num, video_len_num);
            }else if("prev".equals(commands[i])){
                pos_num = getPrev(pos_num);
            }
              pos_num = getJumpOp(pos_num, op_start_num, op_end_num);

        }

        // 숫자로 바꾼걸 가지고 시분으로 바꾼다.
        answer = getTimeFromNum(pos_num);
        
        // 리턴 
        return answer;
    }
    
    public int getNumFromTime(String time){    
        int a = Integer.parseInt(time.split(":")[0])* 60;
        int b = Integer.parseInt(time.split(":")[1]);
        return a + b;
    } 
    
     public String getTimeFromNum(int num){    
        String a = num / 60 < 10 ? 0 +""+ num / 60  : num / 60 + "";
        String b =  num % 60 < 10 ? 0 +""+ num % 60  : num % 60 + "";
        return a +":"+ b;
    } 
    
    public int getNext(int num, int len){
        return Math.min(num + 10, len);
    }
    
    public int getPrev(int num){
        return Math.max(num - 10, 0);
    }
    
    public int getJumpOp(int num, int op_st, int op_en){
        return num <= op_en && num >= op_st ? op_en : num;    
    }
    
    
}