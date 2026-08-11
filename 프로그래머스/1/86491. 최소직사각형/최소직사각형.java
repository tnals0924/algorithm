class Solution {
    public int solution(int[][] sizes) {
        int max = -1;
        int min = -1;
        
        for (int i = 0; i < sizes.length; i++) {
            int w = sizes[i][0];
            int h = sizes[i][1];
            
            int maxValue = Math.max(w, h);
            int minValue = Math.min(w, h);
            
            max = Math.max(max, maxValue);
            min = Math.max(min, minValue);
        }
        
        return max * min;
    }
}