import java.util.Queue;
import java.util.ArrayDeque;

class Solution {
    boolean solution(String s) {
        Queue<Character> queue = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                queue.offer(c); // queue.add(c)도 동일
            } else {
                // 닫는 괄호가 나왔는데 큐가 비어있으면 잘못된 괄호
                if (queue.isEmpty()) {
                    return false;
                }
                queue.poll(); // queue.remove()도 동일
            }
        }

        // 모든 과정을 마친 후 큐가 비어있어야 올바른 괄호
        return queue.isEmpty();
    }
}