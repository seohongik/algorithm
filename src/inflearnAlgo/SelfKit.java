package inflearnAlgo;

import java.util.*;
import java.util.stream.Collectors;

/*
1단계: 재귀 감 잡기

1부터 N까지 출력하기: N = 3이면 1 2 3. 먼저 출력하고 호출할지, 호출하고 출력할지 순서를 바꿔 보세요. 그러면 3 2 1이 나와요.
팩토리얼: N = 5이면 120. 반환값이 있는 재귀의 기본형이에요.
1부터 N까지의 합: N = 10이면 55.
10진수를 2진수로 출력하기: N = 11이면 1011. 1번의 "출력 순서" 감각이 그대로 쓰여요.

2단계: 갈림길이 두 개인 재귀
5. 피보나치 N번째 수: N = 7이면 13. 호출이 두 갈래로 나뉘어요. N을 40쯤으로 올리면 왜 느려지는지도 생각해 보세요.
6. 부분집합 모두 출력하기: {1, 2, 3} → 1 2 3, 1 2, 1 3, 1, 2 3, 2, 3. 바둑이 문제와 같은 "넣는다/안 넣는다" 구조예요.

3단계: 선택지가 여러 개인 재귀
7. 중복순열: 1~3 중 2개를 중복 허용해서 뽑기 → 11 12 13 21 22 23 31 32 33. 갈림길이 두 개가 아니라 N개가 돼요.
8. 순열: 1~3 중 2개를 중복 없이 뽑기 → 12 13 21 23 31 32. 이미 쓴 숫자를 기억하는 visited가 필요해요. 처음 바둑이 코드에서 쓰려던 그 visited가 여기서 제대로 쓰여요.
9. 조합: 1~4 중 2개 뽑기 → 12 13 14 23 24 34. 순서만 다른 건 같은 걸로 쳐요.
*
*/


public class SelfKit {
    public String[] solution(int n) {
        String ans1 = fnc1(1,n,new StringBuilder());

        int ans2= fnc2(n);

        String ans3 = String.valueOf(fnc3(0, n,0));

        StringBuilder sv = new StringBuilder();
        fnc4(n,sv);


        memo = new long[n + 1];
        long ans5 = fnc5(n);

        Set<Integer> curr = new TreeSet<>();
        Set<Integer> add= new TreeSet<>();
        Set<Integer> remove= new TreeSet<>();
        List<Set<Integer>> list = new ArrayList<>();
        List<Set<Integer>> res = new ArrayList<>();
        fnc6(0,new int[]{1, 3, 5, 6, 7, 10},curr,list,6,remove,res);

        if(res.size()>0){
            return "YES";
        }else {
            return "NO";
        }

        System.out.println("부분 집합  "+list);


        return new String[]{ans1,String.valueOf(ans2),ans3, String.valueOf(sv), String.valueOf(ans5)};
    }

    //1-1번 문제
    private String fnc1(int start, int end,StringBuilder sb) {

        if(start>end){
            return sb.toString();
        }else {
            sb.append(start).append(" ");
            return fnc1(start+1, end, sb);
        }

    }

    //1-2번 문제
    private int fnc2(int n) {
        if (n <= 1) return 1;
        return n * fnc2(n - 1);
    }

    //1-3번 문제
    private int fnc3(int start, int end,int sum) {

        if(start>end){
            return sum;
        }else {
            sum+=start;
            return fnc3(start+1,end,sum);
        }

    }

    //1-4번 문제
    private void fnc4(int n , StringBuilder sb) {

        if (n <= 0){
            return;
        }else {
            fnc4(n / 2, sb);     // 먼저 끝까지 내려가고
            sb.append(n % 2);    // 돌아오면서 붙이기
        }
    }
    //1-5번 문제
    long[] memo;
    private long fnc5(int n) {
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];      // 이미 계산했으면 바로 꺼내기
        return memo[n] = fnc5(n - 1) + fnc5(n - 2);  // 계산하고 저장
    }

    long addSum;
    long removeSum;
    //1-6번 문제
    private void fnc6(int p, int[] array, Set<Integer> current, List<Set<Integer>> list, int last, Set<Integer> remove,List<Set<Integer>> res) {
        if (p >= last) {
            list.add(new TreeSet<>(current));
            
            /*
            addSum = current.stream().mapToLong(Integer::longValue).sum();
            removeSum = remove.stream().mapToLong(Integer::longValue).sum();
            //System.out.println(current +"addSum::  "+addSum+" ,, "+remove+"removeSum::  "+removeSum);
            if(addSum==removeSum){
                //System.out.println(current+" ,, "+remove);
                res.add(new TreeSet<>(current));
            }*/
            return;
        }

        // 포함
        current.add(array[p]);
        //remove.remove(array[p]);
        fnc6(p + 1, array, current, list, last,remove,res);
        // 미포함
        current.remove(array[p]);
        //remove.add(array[p]);
        fnc6(p + 1, array, current, list, last,remove,res);

    }
}

class Main{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        SelfKit solution1 = new SelfKit();
        Arrays.toString(solution1.solution(n));

    }
}
