import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int[] answer = {};
        
 
        
        // 배열에 hashamp을 만든다 key 사람 value 메일 받은 횟수 
        HashMap<String, Integer> id_result = new HashMap<>();
        HashMap<String, HashSet<String>> id_report = new HashMap<>();

        for(int i = 0; i < id_list.length; i++){
            id_result.put(id_list[i], 0);
            id_report.put(id_list[i], new HashSet());
        }
        
         for (String r : report) {
                String[] split = r.split(" ");
                String from = split[0]; // 신고한 사람
                String to = split[1];   // 신고당한 사람

                // 신고당한 사람(to)의 HashSet에 신고한 사람(from) 추가
                id_report.get(to).add(from);
        }


        for(int i = 0; i < id_list.length; i++){
           
            if(id_report.get(id_list[i]).size() >= k){
                String[] arr = id_report.get(id_list[i]).toArray(new String[0]);   
                for(int j = 0; j <  arr.length; j++){
                    id_result.put(arr[j], id_result.get(arr[j]) +1);
                }
            }
        }
    
                
          
        
        answer = new int[id_list.length];
        
        for(int i = 0; i < answer.length; i++){
            answer[i] = id_result.get(id_list[i]);
        }
        
        return  answer;
    }
        
}
        