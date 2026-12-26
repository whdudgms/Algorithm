class Solution {
    public int solution(int[][] signals) {
        // 1. 모든 신호등 주기의 최소공배수(LCM) 구하기
        int lcm = 1;
        for (int[] signal : signals) {
            int sum = signal[0] + signal[1] + signal[2];
            lcm = getLCM(lcm, sum);
        }

        // 2. 1초부터 최소공배수 시간까지 탐색
        for (int second = 0; second < lcm; second++) {
            int yellowCount = 0;
            
            for (int i = 0; i < signals.length; i++) {
                int red = signals[i][0];
                int yellow = signals[i][1];
                int green = signals[i][2];
                int sum = red + yellow + green;
                
                // 0-index 기준: 0 ~ sum-1
                int cur = second % sum; 
                
                // 빨간불(0 ~ red-1) 다음부터 노란불(red ~ red+yellow-1)
                if (cur >= red && cur < red + yellow) {
                    yellowCount++;
                }
            }
            
            // 모든 신호등이 노란불이면 해당 시간 반환 (1초부터 시작하므로 +1)
            if (yellowCount == signals.length) {
                return second + 1;
            }
        }

        // 최소공배수 주기 동안 조건을 만족하지 못하면 영원히 불가능
        return -1;
    }

    // 최대공약수 (GCD)
    private int getGCD(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    // 최소공배수 (LCM)
    private int getLCM(int a, int b) {
        return a / getGCD(a, b) * b; // 오버플로우 방지를 위해 먼저 나누기
    }
}