import java.util.*;

class Solution {
    public int solution(String begin, String target, String[] words) {
        int answer = 0;
        Queue<String> queue = new LinkedList<>();
        List<String> wordList = Arrays.asList(words);
        int listSize = wordList.size();
        Set<String> visited = new HashSet<>();
        Map<String, Integer> stepCounts = new HashMap<String, Integer>();
        
        if (!wordList.contains(target)) {
            return 0;
        }
        
        //큐에 처음 집어넣어야 함
        queue.offer(begin);
        
        while (!queue.isEmpty()) {
            String current = queue.poll();
            visited.add(current);
            System.out.println(stepCounts);
            
            for (int i = 0; i < listSize; i++) {
                String nextWord = wordList.get(i);
                
                if (isOnlyOneDifferent(current, nextWord) && !visited.contains(nextWord)) {
                    System.out.println("visited: " + visited);
                    System.out.println("current: " + current + ", nextWord: " + nextWord + ", answer: " + answer);
                    
                    queue.offer(nextWord);
                    
                    stepCounts.put(nextWord, 
                                   (stepCounts.containsKey(nextWord)) ? 
                                   Math.min(stepCounts.getOrDefault(current, 0) + 1, stepCounts.get(nextWord)) 
                                   : stepCounts.getOrDefault(current, 0) + 1
                                  );
                }
            }
        }
        
        return stepCounts.getOrDefault(target, 0);
    }
    
    private boolean isOnlyOneDifferent(String one, String two) {
        int diffCount = 0;
        
        for (int i = 0; i < one.length(); i++) {
            if (one.charAt(i) != two.charAt(i)) {
                diffCount++;
            }
        }
        
        return diffCount == 1;
    }
}