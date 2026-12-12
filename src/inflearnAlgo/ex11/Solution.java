package inflearnAlgo.ex11;

import java.util.*;

public  class Solution {
    public String solution(String s){
        StringBuilder sb = new StringBuilder();
        s=s+" ";
        int lt=0;
        int rt=1;
        int count=1;
        while (lt<s.length()-1){
            if(s.charAt(lt)==s.charAt(rt)){
                rt++;
                count++;
            }else if(s.charAt(lt)!=s.charAt(rt)) {
                sb.append(s.charAt(lt));
                if (count > 1) sb.append(count);
                lt=rt;
                rt++;
                count = 1;
            }
        }
        return sb.toString();
    }
    public String answer(String string){
        return "";
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.println(solution.solution(sc.next()));
    }
}
