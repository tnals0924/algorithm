
import java.util.*;

class Solution {
    public int solution(String[][] relation) {
        int n = relation[0].length;
        Set<Integer> keys = new HashSet<>();

        // 0은 공집합이므로 제외
        for (int mask = 1; mask < (1 << n); mask++) {

            // 1. 최소성 검사
            boolean isAlreadyAdded = false;

            for (int key : keys) {
                if ((mask & key) == key) {
                    isAlreadyAdded = true;
                    break;
                }
            }

            if (isAlreadyAdded) continue;

            // 2. 유일성 검사
            if (isUnique(relation, mask)) {
                keys.add(mask);
            }
        }

        return keys.size();
    }

    private boolean isUnique(String[][] relation, int mask) {
        Set<List<String>> set = new HashSet<>();

        for (String[] tuple : relation) {
            List<String> values = new ArrayList<>();

            for (int j = 0; j < tuple.length; j++) {
                if ((mask & (1 << j)) != 0) {
                    values.add(tuple[j]);
                }
            }

            // 같은 튜플 조합이 이미 존재하면
            // 유일성 위반
            if (!set.add(values)) {
                return false;
            }
        }

        return true;
    }
}