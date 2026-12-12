package inflearnAlgo.ex10;

import java.util.Scanner;

public  class Solution {

    public String solution(String s,String t){

        int[] prev = new int[s.length()];
        int[] tail = new int[s.length()];
        int prevCount=s.length()-1;
        for (int i=0; i<s.length(); i++){
            if(s.charAt(i)==t.charAt(0)){
                prevCount=0;
            }
            prev[i]=prevCount;

            prevCount++;
        }

        int tailCount = s.length()-1;
        for (int i=s.length()-1; i>=0; i--){
            if(s.charAt(i)==t.charAt(0)){
                tailCount=0;
            }
            tail[i]=tailCount;

            tailCount++;

        }
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<s.length(); i++){
            sb.append(Math.min(prev[i],tail[i]));
        }

        return sb.toString().trim();
    }

    public int[] answer(String string,char t){
        int[] ans = new int[string.length()];

        int p=1000;
        for (int i=0; i<string.length(); i++){
            if(string.charAt(i)==t){
                p=0;
                ans[i]=p;
            }else {
                p++;
                ans[i]=p;
            }
        }

        p=1000;
        for (int i=string.length()-1; i>=0; i--){
            if(string.charAt(i)==t){
                p=0;
            }else {
                p++;
                ans[i]=Math.min(ans[i],p);
            }
        }


        return ans;
    }
}

class Main{

    public static void main(String[] args) {

        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.println(solution.solution(sc.next(),sc.next()));
    }
}
