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

    // 알면 가독성은 강의가 더 좋다
    public int answer(int n, int[][] arr) {

        int answer = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 1; i<=n; i++) {
            int cnt=0;
            for (int j = 1; j<=n; j++) {
                for (int k = 1; k <= 5; k++) {
                    if(arr[i][k]==arr[j][k]){ // i번 학생의 k반 j번 학생의 k반 즉 k는 학년
                        cnt++;
                        break; //이 문제는 "같은 반이었던 학생 수"를 세요. 그런데 i와 j가 여러 학년에서 같은 반이었다면, break가 없으면 같은 반이었던 학년 수만큼 cnt가 올라가요.
                    }
                }
            }
            if(cnt>max){
                max = cnt;
                answer = i;
            }
        }


        return answer;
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
        System.out.print(result);

        array = new int[n+1][6];
        for (int i=1; i<=n; i++){

            for (int j =1; j<=5; j++){
                array[i][j]= sc.nextInt();
            }

        }
        result = solution.answer(n,array);
        System.out.print(result);
    }
}