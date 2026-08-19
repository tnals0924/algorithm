import java.util.*;

//가능한 모든 숫자를 조합해서 list에 넣기
//리스트 돌려가며 소수인지 판단
class Solution {
    private int answer = 0;
    List<Integer> answers = new ArrayList<>();
    
    public int solution(String numbers) {
        String[] split = numbers.split("");
        boolean[] visited = new boolean[split.length];
        
        dfs(split, "", visited);
        
        return answer;
    }
    
    public void dfs(String[] numbers, String current, boolean[] visited) {
        if (!current.isEmpty()) {
            int num = Integer.parseInt(current);
            if (isPrime(num) && !answers.contains(num)) {
                answer++;
                answers.add(num);
            }
        }
        
        for (int i = 0; i < numbers.length; i++) {
            if (visited[i]) {
                continue;
            }
            
            visited[i] = true;
            dfs(numbers, numbers[i], visited);
            dfs(numbers, current + numbers[i], visited);
            dfs(numbers, numbers[i] + current, visited);
            visited[i] = false;
        }
    }
    
    //2는 소수다 명심해라
    private boolean isPrime(int number) {
        if (number == 2) return true;
        
        if (number == 1 || number % 2 == 0) return false;
        
        for (int i = 3; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        
        return true;
    }
}