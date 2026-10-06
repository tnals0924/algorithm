class Solution {
    //연속된 거 몇 자리까지 가능?
    //n, n+1, n+2, n+3 ... n+i -> 했을 때 n이 자연수니?
    public int solution(int n) {
        int answer = 0;
        
        for (int i = 0; i < n; i++) {
            //n = (i + 1) * (2a + i) / 2
            //2n = (i + 1) * (2a + i)
            //(2n / (i + 1)) - i = 2a
            double a = ((double) (n * 2) / (double) (i + 1) - (double) i) / 2.0;
            //a가 자연수니?
            
            if (a > 0 && a == Math.floor(a)) {
                answer++;
            }
        }
    
        return answer;
    }
}