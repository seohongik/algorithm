package inflearnAlgo.ex23;

import java.util.*;
public class Solution {

    public int solution(int n, int[][] arr) {
        // 1. 학년별로 반 → 학생 목록
        List<Map<Integer, List<Integer>>> grades = new ArrayList<>();
        for (int k = 0; k < 5; k++) {
            Map<Integer, List<Integer>> map = new HashMap<>();
            for (int i = 0; i < n; i++) {
                map.computeIfAbsent(arr[i][k], key -> new ArrayList<>()).add(i);
            }
            grades.add(map);
        }

        // 2. 학생마다 같은 반이었던 학생을 Set에 모으기
        int answer = 0;
        int max = -1;
        for (int i = 0; i < n; i++) {
            Set<Integer> friends = new HashSet<>();
            for (int k = 0; k < 5; k++) {
                friends.addAll(grades.get(k).get(arr[i][k]));
            }
            friends.remove(i);                 // 자기 자신 제외

            if (friends.size() > max) {        // 동점이면 앞 번호 유지
                max = friends.size();
                answer = i + 1;
            }
        }
        return answer;
    }

    public int answer(int n) {
        return 0;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] array = new int[n][5];
        for (int i=0; i< array.length; i++){

            for (int j =0; j<5; j++){
                array[i][j]= sc.nextInt();
            }

        }
        int result = solution.solution(n,array);
        System.out.println(result);
    }
}