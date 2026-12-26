class Solution {
    public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
        int videoLen = toSeconds(video_len);
        int current = toSeconds(pos);
        int opStart = toSeconds(op_start);
        int opEnd = toSeconds(op_end);

        // 시작 위치 오프닝 체크
        current = skipOpening(current, opStart, opEnd);

        for (String command : commands) {
            if ("next".equals(command)) {
                current = Math.min(current + 10, videoLen);
            } else { // 문제 조건상 "next" 아니면 "prev"
                current = Math.max(current - 10, 0);
            }
            current = skipOpening(current, opStart, opEnd);
        }

        return toTimeFormat(current);
    }

    private int toSeconds(String time) {
        int min = (time.charAt(0) - '0') * 10 + (time.charAt(1) - '0');
        int sec = (time.charAt(3) - '0') * 10 + (time.charAt(4) - '0');
        return min * 60 + sec;
    }

    private String toTimeFormat(int totalSeconds) {
        return String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);
    }

    private int skipOpening(int current, int opStart, int opEnd) {
        return (opStart <= current && current <= opEnd) ? opEnd : current;
    }
}