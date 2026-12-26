import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int n = id_list.length;
        int[] answer = new int[n];

        // 1. 유저 이름 -> answer 배열의 인덱스 매핑
        Map<String, Integer> idxMap = new HashMap<>(n);
        for (int i = 0; i < n; i++) {
            idxMap.put(id_list[i], i);
        }

        // 2. 중복 신고 제거를 먼저 수행 (split 호출 횟수 최소화)
        Set<String> uniqueReports = new HashSet<>(Arrays.asList(report));

        // 3. 신고당한 사람 -> 신고한 사람 목록 저장
        Map<String, List<String>> reportedBy = new HashMap<>();
        for (String r : uniqueReports) {
            int spaceIdx = r.indexOf(' ');
            String from = r.substring(0, spaceIdx);
            String to = r.substring(spaceIdx + 1);

            reportedBy.computeIfAbsent(to, x -> new ArrayList<>()).add(from);
        }

        // 4. k번 이상 신고당한 사람의 신고자들에게 메일 횟수 즉시 누적
        for (List<String> reporters : reportedBy.values()) {
            if (reporters.size() >= k) {
                for (String reporter : reporters) {
                    answer[idxMap.get(reporter)]++;
                }
            }
        }

        return answer;
    }
}