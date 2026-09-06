import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int answer = n - lost.length;
        List<Integer> r = new ArrayList<>();
        List<Integer> l = new ArrayList<>();
        
        for (int i = 0; i < reserve.length; i++) {
            r.add(reserve[i]);
        }
        
        for (int i = 0; i < lost.length; i++) {
            l.add(lost[i]);
        }
        
        Arrays.sort(lost);
        
        for (int i = 0; i < lost.length; i++) {
            int current = lost[i];
            int prev = current - 1;
            int next = current + 1;
            //System.out.println("lost=" + current);
            
            if (r.contains(current)) {
                r.remove(Integer.valueOf(current));
                answer++;
                //System.out.println("r에도 있음. 넘어가");
                continue;
            }
            
            //이전에 있다면? -> 나도 없어(도난당함, 이미 빌려줌)
            if (r.contains(prev)) {
                if (l.contains(prev)) {
                    continue;
                }
                //System.out.println("prev");
                r.remove(Integer.valueOf(prev));
                answer++;
            }
            else if (r.contains(next)) { //이후에 있다면? -> 도난 체크 ->
                if (l.contains(next)) {
                    //System.out.println("r에도 있고 l에도 있음. 다음 loop때 삭제");
                    continue;
                }
                //System.out.println("next");
                r.remove(Integer.valueOf(next));
                answer++;
            }
        }
            
        return answer;
    }
}