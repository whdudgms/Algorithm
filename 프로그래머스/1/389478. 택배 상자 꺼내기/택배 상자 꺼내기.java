class Solution {
    public int solution(int n, int w, int num) {
        int rows = (n + w - 1) / w;
        int[][] box = new int[rows][w];

        int current = 1;
        int targetRow = 0;
        int targetCol = 0;

        for (int r = 0; r < rows; r++) {
            if (r % 2 == 0) {
                // 짝수 층: 왼쪽 -> 오른쪽
                for (int c = 0; c < w && current <= n; c++) {
                    box[r][c] = current;
                    if (current == num) {
                        targetRow = r;
                        targetCol = c;
                    }
                    current++;
                }
            } else {
                // 홀수 층: 오른쪽 -> 왼쪽
                for (int c = w - 1; c >= 0 && current <= n; c--) {
                    box[r][c] = current;
                    if (current == num) {
                        targetRow = r;
                        targetCol = c;
                    }
                    current++;
                }
            }
        }

        int answer = 0;
        for (int r = targetRow; r < rows; r++) {
            if (box[r][targetCol] != 0) {
                answer++;
            }
        }
        return answer;
    }
}