package inflearnAlgo.ex20;

import java.util.*;


class Score implements Comparable<Score>{

    int index;
    int score;
    public Score(int index, int score){
        this.index=index;
        this.score=score;
    }

    @Override
    public int compareTo(Score o) {
        if (this.score != o.score) {
            return Integer.compare(o.score,this.score);
        }
        return Integer.compare(this.index, o.index);
    }
}

public class Solution {

    public List<Integer> solution(int a, int[] array) {

        List<Score> scores = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            scores.add(new Score(i + 1, array[i]));
        }

        Collections.sort(scores);

        // ↓ 여기부터 수정
        int[] rank = new int[array.length];
        for (int i = 0; i < scores.size(); i++) {
            Score cur = scores.get(i);
            if (i > 0 && cur.score == scores.get(i - 1).score) {
                rank[cur.index - 1] = rank[scores.get(i - 1).index - 1]; // 동점이면 앞 사람 등수
            } else {
                rank[cur.index - 1] = i + 1;                             // 정렬 위치 + 1
            }
        }

        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < rank.length; i++) {
            list.add(rank[i]);
        }
        // ↑ 여기까지 수정

        return list;
    }

    private int[] answer(int n, int[] arr){
        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {
            int cnt = 1;
            for (int j = 0; j < n; j++) {
                if(arr[j]>arr[i]){
                    cnt++;
                }
            }
            answer[i] = cnt;
        }
        return answer;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        int i=0;
        while (n-- >0){
            array[i]=sc.nextInt();
            i++;
        }

        List<Integer> result = solution.solution(i,array);
        StringBuilder sb = new StringBuilder();
        for (int a=0; a<result.size(); a++){

            sb.append(result.get(a));
            if(a<result.size()-1){
                sb.append(" ");
            }

        }

        System.out.print(sb.toString());

    }
}