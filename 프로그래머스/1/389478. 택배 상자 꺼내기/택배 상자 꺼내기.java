import java.util.*;

// 0층 1부터 w까지 왼 -> 오, 1층 w+1부터 2w까지 오 -> 왼 
// 층의 번호가 짝수인지 홀수인지에 따라서 값이 바뀔 수 있음
class Solution {
     /**
     * n 전체 택배 상자의 개수
     * w 한 층에 놓이는 택배 상자의 가로 개수
     * num 꺼내려고 하는 택배 상자의 번호
     */
    public int solution(int n, int w, int num) {
        // 세로 줄 리스트 배열 (0 based)
        List<Integer>[] cols = new ArrayList[w];
        for (int i = 0; i < w; i++) {
            cols[i] = new ArrayList<>();
        }
        
        // 1번부터 N번까지 상자를 쌓는다
        for (int i = 1; i <= n; i++) {
            // 현재 상자가 몇 층에 쌓이는지 계산한다
            int floor = (i - 1) / w;
            int index; // 인덱스 저장
            
            if (floor % 2 == 0) { // 짝수 층이면 왼 -> 오
                index = (i - 1) % w; // 위치
            } else { // 홀수 층이면 오 -> 왼
                index = w - 1 - ((i - 1) % w);
            }
            cols[index].add(i);
        }
        
        int count = 0; // 최종적으로 꺼내야 할 상자의 수
        
        for (List<Integer> col : cols) {
            int boxIndex = -1;
            for (int i = 0; i < col.size(); i++) {
                if (col.get(i).equals(num)) { // 상자의 인덱스 찾기
                    boxIndex = i;
                    break;
                }
            }
            
            if (boxIndex != -1) {
                count = col.size() - boxIndex;
                break;
            }
        }
        return count;
    }
}