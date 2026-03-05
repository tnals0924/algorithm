class Solution {
    int answer = 0;
    int[] numbers;
    int target;
    
    void dfs(int index, int sum) {
        //System.out.println("dfs [index: " + index + "], [sum: " + sum + "]");
        //탈출
        if (index == numbers.length) {
            if (sum == target) {
                answer++;
            }
            return;
        }
        
        //동작
        dfs(index + 1, sum + numbers[index]);
        dfs(index + 1, sum - numbers[index]);
    }
    
    public int solution(int[] numbers, int target) {
        this.numbers = numbers;
        this.target = target;
        
        dfs(0, 0);
        
        return answer;
    }
}