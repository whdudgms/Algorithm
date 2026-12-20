import java.util.Arrays;

class Solution {
    public int solution(int[] mats, String[][] park) {
        int rows = park.length;
        int cols = park[0].length;
        int maxL = 0; // 공원에 깔 수 있는 가장 큰 정사각형 변의 길이

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // 시작점이 빈칸("-1")이 아니면 패스
                if (!"-1".equals(park[i][j])) continue;

                int size = 1; // 일단 1x1은 가능
                boolean canExpand = true;

                // size를 1씩 키워가며 (i + size, j + size)가 범위 안인지 확인
                while (i + size < rows && j + size < cols && canExpand) {
                    // 1. 새로 추가되는 오른쪽 세로줄 확인
                    for (int r = i; r <= i + size; r++) {
                        if (!"-1".equals(park[r][j + size])) {
                            canExpand = false;
                            break;
                        }
                    }
                    // 2. 새로 추가되는 아래쪽 가로줄 확인
                    if (canExpand) {
                        for (int c = j; c <= j + size; c++) {
                            if (!"-1".equals(park[i + size][c])) {
                                canExpand = false;
                                break;
                            }
                        }
                    }

                    // 테두리가 모두 "-1"이면 크기를 1 키움
                    if (canExpand) {
                        size++;
                    }
                }
                
                maxL = Math.max(maxL, size);
            }
        }

        // mats 정렬 후 maxL 이하인 가장 큰 값 찾기 (없으면 -1)
        Arrays.sort(mats);
        int answer = -1;
        for (int mat : mats) {
            if (mat <= maxL) {
                answer = mat;
            }
        }

        return answer;
    }
}