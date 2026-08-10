import java.util.*;

class Solution {
    //낮은 순서대로 쭉 정렬해서 for문 돌려가며 h를 조절한다.
    public int solution(int[] citations) {
        Arrays.sort(citations);
        
        int h = 0;
        
        while (isH(h, citations)) {
            h++;
        }
        
        return h - 1;
    }
    
    private boolean isH(int h, int[] citations) {
        int overH = 0;
        int underH = 0;
        
        for (int i = 0; i < citations.length; i++) {
            if (citations[i] >= h) {
                overH++;
            } else {
                underH++;
            }
        }
        
        return overH >= h;
    }
}