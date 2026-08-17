import java.util.*;

//1. 노란색을 직사각형으로 만드는 경우의 수 확인
//2. 갈색으로 둘러싸기 -> 노랑색 (가로*2 + 세로*2) + 4
//3. 답: (노란색 가로 + 2) * (노란색 세로 + 2)
class Solution {
    public int[] solution(int brown, int yellow) {
        List<int[]> yellowRect = buildYellowRect(yellow);
        
        for (int i = 0; i < yellowRect.size(); i++) {
            int[] current = yellowRect.get(i);
            int w = current[0];
            int h = current[1];
            
            //System.out.println("w: " + w + ", h: " + h);
            
            if (w * 2 + h * 2 + 4 == brown) {
                return new int[] { w + 2, h + 2 };
            }
        }
        
        return null;
    }
    
    public List<int[]> buildYellowRect(int yellow) {
        List<int[]> yellowRect = new ArrayList<>();
        
        for (int i = 1; i <= Math.sqrt(yellow); i++) {
            if (yellow % i != 0) {
                continue;
            }
            
            yellowRect.add(new int[] { yellow / i, i });
        }
        
        return yellowRect;
    }
}