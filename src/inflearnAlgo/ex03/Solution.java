package inflearnAlgo.ex03;

import java.util.Scanner;

public class Solution {

    String solution(String string){
        String[] array = string.split(" ");

        int leng =  Integer.MIN_VALUE;
        int index = 0;
        for (int i = 0; i < array.length; i++){
            if(array[i].length()>leng){
                leng = array[i].length();
                index = i;
            }
        }

        return array[index];
    }

    String answer(String string){
        String[] array = string.split(" ");

        String answer ="";
        int max =  Integer.MIN_VALUE;
        for (String x : array){
            int len = x.length();
            if(len>max){
                max = len;
                answer= x;
            }
        }
        return answer;
    }

    // 새로운 풀이
    String answerIndexOf(String string){
        String answer ="";
        int pos=0;
        int max =  Integer.MIN_VALUE;
        while ((pos = string.indexOf(' '))!= -1){
            String tem = string.substring(0,pos);
            int len = tem.length();
            if(len>max){
                max = len;
                answer= tem;
            }
            string = string.substring(pos+1);
        }

        // 마지막 단어 처리용
        if(string.length()>max){
            max = string.length();
            answer= string;
        }


        return answer;
    }
}

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Solution s=new Solution();
        String string=in.nextLine();
        System.out.println(s.answerIndexOf(string));
    }
}