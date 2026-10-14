import java.util.*;

class Solution {
    public int solution(int N, int number) {
        //dp: N번 반복해서 나온 수들 집합
        List<Set<Integer>> dp = new ArrayList<>();
        
        for (int i = 0; i <= 8; i++) {
            dp.add(new HashSet<>());
        }
        
        for (int i = 1; i <= 8; i++) { //i = N을 사용한 개수 (N을 i번 사용해서 만들 수 있는 경우의 수 모두 집합에 넣기)
            int repeatN = Integer.parseInt(String.valueOf(N).repeat(i));
            dp.get(i).add(repeatN);
        
            for (int j = 1; j < i; j++) {
                for (int a : dp.get(j)) { //j: 0~i전 이니까 i=4라면 투포인터로 dp의 모든 경우의 수를 훑어서 사칙연산을 진행함 -> 중간 넘어가는 지점부터 겹치는 게 생김 but, 자료구조 Set을 쓰기 때문에 중복 제거 
                    for (int b : dp.get(i - j)) {
                        dp.get(i).add(a + b);
                        //뺄셈 서로 빼는 거 고려
                        dp.get(i).add(a - b);
                        dp.get(i).add(b - a);
                        
                        dp.get(i).add(a * b);
                        
                        //분모가 0이 아닌 경우 고려
                        if (a != 0) dp.get(i).add(b / a);
                        if (b != 0) dp.get(i).add(a / b);
                    }
                }
            }
                            
            if (dp.get(i).contains(number)) {
                return i;
            }
        }
        
        return -1;
    }
}