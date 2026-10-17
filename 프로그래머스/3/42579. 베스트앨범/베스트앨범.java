import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        PriorityQueue<Genre> pq = new PriorityQueue<>((a, b) -> b.total - a.total);
        //g -> PQ<Music> -> 앞에 2개만 뽑아올 수 있게
        Map<String, Genre> genreMap = new HashMap<>();
        
        for (int i = 0; i < genres.length; i++) {
            String currentGenre = genres[i];
            Genre genre = genreMap.getOrDefault(currentGenre, new Genre(currentGenre));
            genre.addMusic(new Music(i, currentGenre, plays[i]));
            genreMap.putIfAbsent(currentGenre, genre);
        }
        
        for (String key : genreMap.keySet()) {
            Genre genre = genreMap.get(key);
            pq.offer(genre);
        }
        
        List<Integer> list = new ArrayList<>();
        
        while (!pq.isEmpty()) {
            Genre current = pq.poll();
            
            //장르의 곡이 하나라면 하나만 선택하기 -> 문제 조건 꼼꼼히 읽자;
            
            int count = 0;
            
            while (!current.musics.isEmpty() && count < 2) {
                list.add(current.musics.poll().id);
                count++;
            }
        }
        
        int[] answer = new int[list.size()];
        
        for (int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i);
        }
        
        return answer;
    }
    
    class Genre {
        String genre;
        PriorityQueue<Music> musics;
        int total;
        
        public Genre(String genre) {
            this.genre = genre;
            musics = new PriorityQueue<>((a, b) -> (a.play == b.play) ? a.id - b.id : b.play - a.play);
        }
        
        public void addMusic(Music music) {
            musics.offer(music);
            total += music.play;
            //System.out.println("music add = " + music.toString());
        }
        
        public String toString() {
            return "genre=" + genre;
        }
    }
    
    class Music {
        int id;
        String genre;
        int play;
        
        public Music(int id, String genre, int play) {
            this.id = id;
            this.genre = genre;
            this.play = play;
        }
        
        public String toString() {
            return "[id=" + id + ",genre=" + genre + ",play=" + play + "]"; 
        }
    }
    
    //a a b b c c 순으로 정렬인데 그 안에서도 정렬이 있음.
}