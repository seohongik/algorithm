package inflearnAlgo.ex15;

import java.util.*;

public class Solution {

    // 1 가위
    // 2 바위
    // 3 보
    public List<String> solution(int[] a,int[] b) {

        List<String> result = new ArrayList<>();
        for (int i=0; i<a.length; i++){

            if(Math.abs(a[i]-b[i])==1){
                if(a[i]>b[i]){
                    result.add("A");
                }else if(a[i]<b[i]){
                    result.add("B");
                }
            }else if(Math.abs(a[i]-b[i])==2){
                if(a[i]>b[i]){
                    result.add("B");
                }else if(a[i]<b[i]){
                    result.add("A");
                }
            }else if(Math.abs(a[i]-b[i])==0){
                result.add("D");
            }

        }

        return result;
    }

    public String answer(int[] a,int[] b) {
        String answer = "";
        for (int i=0; i<a.length; i++){
            if(a[i]==b[i]){
                answer+="D";
            }else if(a[i]==1&&b[i]==3){
                answer+="A";
            }else if(a[i]==2&&b[i]==1){
                answer+="A";
            }else if(a[i]==3&&b[i]==2){
                answer+="A";
            }else {
                answer+="B";
            }
        }

        return answer;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = n1;
        int[] arrayA = new int[n1];
        int[] arrayB = new int[n1];
        int i = 0;
        while (n1-- > 0) {
            arrayA[i] = sc.nextInt();
            i++;
        }
        i = 0;
        while (n2-- > 0) {
            arrayB[i] = sc.nextInt();
            i++;
        }
        List<String > result = solution.solution(arrayA,arrayB);
        for (int a=0; a<result.size(); a++) {
            System.out.println(result.get(a));
        }
    }
}