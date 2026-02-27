import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        Map<String, String> itemMap = new HashMap<String, String>();
        Map<String, Integer> categoryMap = new HashMap<String, Integer>();
        
        //1. 카테고리별 아이템 개수와 아이템별 카테고리 등록
        for (int i = 0; i < clothes.length; i++) {
            String item = clothes[i][0];
            String category = clothes[i][1];
            
            itemMap.put(item, category);
            categoryMap.put(category, categoryMap.getOrDefault(category, 0) + 1);
        }
        
        int count = 1;
        
        for (String category : categoryMap.keySet()) {
            count *= (categoryMap.get(category) + 1);
        }
        
        count--;
        
        return count;
    }
}