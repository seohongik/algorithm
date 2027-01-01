package inflearnAlgo.ex48;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class Solution {
    public List<Integer> solution(int[] a) {
        List<Integer> list = new ArrayList<>();
        int n = a.length;
        int lt = 0;
        int rt = n - 1;

        // 1. 왼쪽에서부터 오름차순이 깨지는 첫 지점 찾기
        while (lt < n - 1 && a[lt] <= a[lt + 1]) {
            lt++;
        }

        // 2. 오른쪽에서부터 오름차순이 깨지는 첫 지점 찾기
        while (rt > 0 && a[rt - 1] <= a[rt]) {
            rt--;
        }

        // 3. 핵심 예외 처리 (중복된 키가 있을 때)
        // 예: [120, 150, 150, 130, 160] -> lt는 두 번째 150(인덱스 2)에서 멈춤.
        // 실제로 130과 자리를 바꾼 건 첫 번째 150(인덱스 1)이므로 왼쪽으로 당겨줌.
        while (lt > 0 && a[lt - 1] == a[lt]) {
            lt--;
        }

        // 예: [120, 150, 130, 130, 160] -> rt는 첫 번째 130(인덱스 2)에서 멈춤.
        // 실제로 150과 자리를 바꾼 건 마지막 130(인덱스 3)이므로 오른쪽으로 밀어줌.
        while (rt < n - 1 && a[rt] == a[rt + 1]) {
            rt++;
        }

        // 1-based index 변환 후 반환
        list.add(lt + 1);
        list.add(rt + 1);

        return list;
    }

}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] unsortedArray = new int[n];
        for (int i=0; i<n; i++){
            unsortedArray[i]= sc.nextInt();;
        }
        List<Integer> result=solution.solution(unsortedArray);

        for (int x :result){
            System.out.print(x+" ");
        }
    }
}