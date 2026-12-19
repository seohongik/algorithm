package inflearnAlgo.ex33;

import java.util.*;

public class Solution {

    public List<Integer>  solution(int k,  int[] array) {
        List<Integer> res = new ArrayList<>();
        Map<Integer,Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < array.length; i++) {
            map.put(array[i], 0);
        }
        for (int i = 0; i < k; i++) {
            map.put(array[i], map.getOrDefault(array[i], 0) + 1);
        }
        int lt = 0;
        int rt = k;

        while (rt<array.length) {
            res.add((int) map.entrySet().stream().filter(entry -> entry.getValue() != 0).count());
            map.put(array[lt], map.getOrDefault(array[lt], 0) - 1);
            map.put(array[rt], map.getOrDefault(array[rt], 0) + 1);
            lt++;
            rt++;
        }
        res.add((int) map.entrySet().stream().filter(entry -> entry.getValue() != 0).count());

        return res;
    }

}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] array = new int[n];
        int i=0;
        while (i<array.length){
            array[i++] = sc.nextInt();
        }

        List<Integer> result = solution.solution(k, array);

        StringBuilder sb = new StringBuilder();
        for (int a = 0; a < result.size(); a++) {
            if (a > 0) sb.append(" ");
            sb.append(result.get(a));
        }
        System.out.print(sb);
    }
}