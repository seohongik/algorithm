package inflearnAlgo;

import java.util.Arrays;
import java.util.Scanner;

public class SelfKit {
    public String[] solution(int n) {
        String ans1 = fnc1(1,n,new StringBuilder());
        int ans2= fnc2(n);
        String ans3 = String.valueOf(fnc3(0, n,0));
        StringBuilder sv = new StringBuilder();
        fnc4(n,sv);
        return new String[]{ans1,String.valueOf(ans2),ans3, String.valueOf(sv)};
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
}

class Main{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        SelfKit solution1 = new SelfKit();
        System.out.print(Arrays.toString(solution1.solution(n)));
    }
}
