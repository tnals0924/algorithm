import java.util.*;

class Solution {
    //불량사용자 스캔 -> 글자 수가 같고, * 빼고 모든 문자열이 같은지
    //1번 경우 2개, 2번 3개라면 그냥 곱하기 -> 겹치는 경우는? -> visited로 빼기?
    List<Integer>[] candidates;
    Set<Integer> set = new HashSet<>();
    
    public int solution(String[] user_id, String[] banned_id) {
        int bannedSize = banned_id.length;
        candidates = new ArrayList[bannedSize];
        
        for (int i = 0; i < bannedSize; i++) {
            candidates[i] = new ArrayList<>();
        }
        
        for (int i = 0; i < user_id.length; i++) {
            String id = user_id[i];
            List<Integer> masked = checkAndGetCandidates(id, banned_id);
            //System.out.println("masked=" + masked);
            
            if (masked.isEmpty()) continue;
            
            for (int m : masked) {
                candidates[m].add(i);
            }
        }
        
        //조합하기
        maskSet(0, 0, bannedSize);
        
        return set.size();
    }
    
    private void maskSet(int index, int mask, int length) {
        //System.out.println("maskSet [index=" + index + ", mask=" + Integer.toBinaryString(mask) + ", length=" + length);
        if (Integer.bitCount(mask) == length) {
            //System.out.println("set에 저장=" + mask);
            set.add(mask);
            return;
        }
        
        if (index >= length) return;
        
        List<Integer> list = candidates[index];
        //System.out.println("list=" + list.toString());
        
        for (int i = 0; i < list.size(); i++) {
            maskSet(index + 1, mask | (1 << list.get(i)), length);
        }
    }
    
    //불량사용자 스캔
    private List<Integer> checkAndGetCandidates(String id, String[] banned) {
        List<Integer> nums = new ArrayList<>();
        
        for (int i = 0; i < banned.length; i++) {
            int same = 0;
            String masked = banned[i];
            
            if (id.length() != masked.length()) continue;
            
            for (int j = 0; j < masked.length(); j++) {
                char m = masked.charAt(j);
                char ic = id.charAt(j);
                //System.out.println("same=" + same + ", m=" + m + ", ic=" + ic);
                
                if (m == '*' || m == ic) {
                    //System.out.println("same");
                    same++;
                }
            }
            
            if (same == masked.length()) {
                nums.add(i);
            }
        }
        
        return nums;
    }
}