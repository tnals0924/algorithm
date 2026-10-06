import java.util.*;

class Solution {
    //1. s에서 모든 0 제거
    //2. s.length()를 이진법으로 바꾸기
    int zero = 0;
    public int[] solution(String s) {
        String text = new String(s);
        int count = 0;
        
        while (!"1".equals(text)) {
            text = convertBinaryAndGetZeroCount(text);
            count++;
        }

        return new int[] { count, zero };
    }
    
    private String convertBinaryAndGetZeroCount(String s) {
        StringBuilder builder = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '0') {
                builder.append(s.charAt(i));
            } else {
                zero++;
            }
        }
        
        return Integer.toBinaryString(builder.toString().length());
    }
}