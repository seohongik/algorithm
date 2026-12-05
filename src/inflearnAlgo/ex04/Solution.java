package inflearnAlgo.ex04;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Solution {

    String solution(String string){

        StringBuilder sb=new StringBuilder(string);

        return sb.reverse().toString();
    }

    String solution2(String string){
        char[] array =  string.toCharArray();
        for (int i = 0, j= array.length-1; i < array.length/2; i++,j--) {
            char temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
        StringBuilder sb=new StringBuilder();
        for (int i=0; i<array.length; i++){
            sb.append(array[i]);
        }
        return sb.toString();
    }

    List<String> answer(String[] string){
        ArrayList<String> answer=new ArrayList<>();
        for (String x :string){
            String temp = new StringBuilder(x).reverse().toString();
            answer.add(temp);
        }
        return answer;
    }

}

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Solution s=new Solution();

        int N =  in.nextInt();
        while (N-- >0){
            String string = in.next();
            String answer = s.solution(string);
            System.out.println(answer);
        }
    }
}