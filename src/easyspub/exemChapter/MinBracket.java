package easyspub.exemChapter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/*
*
100-40+50+74-30+29-45+43+11
* */
public class MinBracket {

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();

        Stack<String> stack = new Stack<>();
        stack.push("(");
        for (int i = 0, j=1; j <str.length() ; i++,j++) {

            if(str.charAt(i)=='-'){
                stack.push("-(");
            }else if(str.charAt(j)=='-'){
                stack.push(str.charAt(i)+")");
            }else {
                stack.push(str.charAt(i)+"");
            }

        }

        stack.push(str.charAt(str.length()-1)+")");

        String calcStr = stack.stream().collect(Collectors.joining("")).toString();
        System.out.println(calcStr);
        List<String> resultList = new ArrayList<>();

        Matcher matcher = Pattern.compile("\\(([^)]+)\\)").matcher(calcStr);
        while (matcher.find()) {
            resultList.add(matcher.group(1)); // "(100)" 전체를 원하시면 group(0)
        }
        System.out.println(resultList);

        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < resultList.size(); i++) {

            String[] numbers = resultList.get(i).split("\\+");

            int sum = 0;
            for (String num : numbers) {
                // 2. 각 문자열 숫자를 정수로 변환해서 합산 (공백 제거 trim 포함)
                sum += Integer.parseInt(num.trim());
            }

            list.add(sum);
        }

        int result = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            result-=list.get(i);
        }
        System.out.println(result);

        /*-------------------------------------풀이 2 ----------------------------*/

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 1. '-'를 기준으로 전체 식을 나눕니다.
        String[] subtractGroup = br.readLine().split("-");

        int result2 = 0;

        for (int i = 0; i < subtractGroup.length; i++) {
            int tempSum = 0;

            // 2. 각 그룹 내부의 '+'로 연결된 숫자들을 더합니다.
            String[] additionGroup = subtractGroup[i].split("\\+");
            for (String num : additionGroup) {
                tempSum += Integer.parseInt(num);
            }

            // 3. 첫 번째 그룹은 더하고, 두 번째 그룹부터는 모두 뺍니다.
            if (i == 0) {
                result2 += tempSum;
            } else {
                result2 -= tempSum;
            }
        }

        System.out.println(result2);
    }
}
