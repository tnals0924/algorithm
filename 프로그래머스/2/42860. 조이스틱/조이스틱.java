class Solution {
    public int solution(String name) {
        int answer = 0;
        int length = name.length();

        // ① 알파벳 변경 횟수
        for (int i = 0; i < length; i++) {
            char c = name.charAt(i);

            answer += Math.min(
                c - 'A',
                'Z' - c + 1
            );
        }

        // ② 커서 이동 횟수
        int move = length - 1;

        for (int i = 0; i < length; i++) {

            // 현재 위치 다음에 있는 A들을 건너뜀
            int next = i + 1;

            while (next < length && name.charAt(next) == 'A') {
                next++;
            }

            // 방향을 바꾸는 두 가지 경우
            int rightThenLeft =
                i * 2 + (length - next);

            int leftThenRight =
                i + (length - next) * 2;

            // 가장 짧은 방법 선택
            move = Math.min(
                move,
                Math.min(rightThenLeft, leftThenRight)
            );
        }

        return answer + move;
    }
}