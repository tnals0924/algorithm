import java.lang.Math;
import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> compareFirstDigit(a, b));
        String answer = "";
        
        for (int i = 0; i < numbers.length; i++) {
            pq.offer(numbers[i]);
        }
        
        if (pq.peek() == 0) {
            return "0";
        }
        
        StringBuilder builder = new StringBuilder(answer);
        
        while (!pq.isEmpty()) {
            builder.append(pq.poll());
        }
        
        return builder.toString();
    }
    
    private int compareFirstDigit(int a, int b) {
        String as = String.valueOf(a);
        String bs = String.valueOf(b);
        int compare = Integer.valueOf(bs.charAt(0)) - Integer.valueOf(as.charAt(0));
        
        if (compare == 0) {
            int lengthGap = as.length() - bs.length();
            
            if (lengthGap == 0) {
                compare = b - a;
            } else {
                compare = Integer.parseInt(bs + as) - Integer.parseInt(as + bs);
            }
        }
        
        return compare;
    }
}

//첫자리 비교
//같다 -> 자릿수 비교
//자릿수 다름 -> 큰놈이 그 다음자리수가 큰가? 이 정도는 두 개 붙여봐서 빼기?
//자릿수 같음 -> 숫자로 비교