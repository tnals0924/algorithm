import java.util.*;

//1. progresss에 매일 speed를 더해줘
//2. 앞 번호가 먼저 100을 넘었다면 빼줘
//3. 이 때 순차적으로 계속 빼서 100을 넘은 것들을 같이 빼고 카운트해줘
//4. 없어질 때까지 반복해

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        List<Integer> answerList = new ArrayList<Integer>();
        Stack<Integer> stack = new Stack<Integer>();
        int taskCount = progresses.length;
        
        for (int i = 0; i < taskCount; i++) {
            stack.push(progresses[taskCount - i - 1]);
        }
        
        int completed = 0;
        
        while (!stack.isEmpty()) {
            for (int i = 0; i < taskCount; i++) {
                int currentTask = stack.get(taskCount - i - 1);
                int newTask = currentTask + speeds[i + completed];
                
                stack.set(taskCount - i - 1, newTask);
            }
            
            int first = stack.peek();
            
            if (first < 100) {
                continue;
            }
            
            int completedAtPhase = 0;
            
            while (stack.peek() >= 100) {
                stack.pop();
                completedAtPhase++;
                
                if (stack.isEmpty()) {
                    break;
                }
            }
            
            completed += completedAtPhase;
            answerList.add(completedAtPhase);
            taskCount -= completedAtPhase;
        }
        
        int answerSize = answerList.size();
        int[] answer = new int[answerSize];
        
        for (int i = 0; i < answerList.size(); i++) {
            answer[i] = answerList.get(i);
        }
        
        return answer;
    }
}