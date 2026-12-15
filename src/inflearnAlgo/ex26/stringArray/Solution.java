package inflearnAlgo.ex26.stringArray;

import java.util.*;

public class Solution {

    public List<String> solution(String[] a, String[] b) {
        Arrays.sort(a);
        Arrays.sort(b);
        int p1 = 0, p2 = 0;
        List<String> result = new ArrayList<>();
        while (p1 < a.length && p2 < b.length) {
            int cmp = a[p1].compareTo(b[p2]);
            if (cmp == 0) { result.add(a[p1]); p1++; p2++; }
            else if (cmp < 0) p1++;
            else p2++;
        }
        return result;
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
        String [] arrayA = new String[n];
        for (int i=0; i< arrayA.length; i++){
            arrayA[i]= sc.next();
        }
        int m = sc.nextInt();
        String[] arrayB = new String[m];
        for (int j =0; j<arrayB.length; j++){
            arrayB[j]= sc.next();
        }
        List<String> result = solution.solution(arrayA,arrayB);

        if(result.isEmpty()){
            System.out.print("NONE");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < result.size(); k++) {
            if (k > 0) sb.append(" ");
            sb.append(result.get(k));
        }
        System.out.print(sb);
    }
}