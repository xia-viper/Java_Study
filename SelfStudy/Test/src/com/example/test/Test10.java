package com.example.test;

import java.util.Random;
import java.util.Scanner;
//双色球,彩票中奖代码
public class Test10 {
    public static void main(String[] args) {
        int[] number = createNumbers();
        for (int i = 0; i < number.length; i++) {
            System.out.print(number[i] + " ");
        }
        System.out.println("===============");
        int[] userNumber = userInputNumber();
        //定义计数器，记录红球号码正确个数
        int countred = 0;
        //定义计数器，记录蓝球号码正确个数
        int countblue = 0;
        for(int i = 0; i < userNumber.length - 1; i++){
            for(int j = 0; j < userNumber.length - 1; j++){
                if(userNumber[i] == number[j]){
                    countred++;
                    break;
                }
            }
        }
        if(userNumber[6] == number[6]){
            countblue++;
        }
        System.out.println("红球号码正确个数为：" + countred);
        System.out.println("蓝球号码正确个数为：" + countblue);
        if(countred == 6 && countblue == 1){
            System.out.println("恭喜你，中奖1000万");
        }else if(countred == 6 && countblue == 0){
            System.out.println("恭喜你，中奖500万");
        }else if(countred == 5 && countblue == 1){
            System.out.println("恭喜你，中奖3000元");
        }else if(countred == 5 && countblue == 0 || countred == 4 && countblue == 1){
            System.out.println("恭喜你，中奖200元");
        }
        else if(countred == 4 && countblue == 0 || countred == 3 && countblue == 1){
            System.out.println("恭喜你，中奖50元");
        }else if(countred == 3 && countblue == 0 || countred == 2 && countblue == 1){
            System.out.println("恭喜你，中奖10元");
        }else if (countred == 2 && countblue == 0){
            System.out.println("恭喜你，中奖5元");
        }else {
            System.out.println("很遗憾，没有中奖");
        }
    }
    //用户输入号码
    public static int[] userInputNumber(){
        int[] number = new int[7];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 6; ) {
            System.out.println("请输入第" + (i+1) + "个红球号码：");
            int redNumber = sc.nextInt();
            if(redNumber >=0 && redNumber <= 33){
                boolean flag = contains(number, redNumber);
                if(!flag){
                    number[i] = redNumber;
                    i++;
                }else{
                    System.out.println("红球号码重复，请重新输入");
                }
            }else{
                System.out.println("红球号码输入错误，请重新输入");
            }
            number[i] = redNumber;
        }
        System.out.println("请输入蓝球号码：");
        while(true){
            int blueNumber = sc.nextInt();
            if(blueNumber >= 1 && blueNumber <= 16){
                number[6] = blueNumber;
                break;
            }else{
                System.out.println("蓝球号码输入错误，请重新输入");
            }
        }
        return number;
    }
    //创建中奖号码
    public static int[] createNumbers(){
        int[] number = new int[7];
        Random r = new Random();
        for (int i = 0; i < 6;) {
            int redNumber = r.nextInt(33) + 1;
            boolean flag = contains(number, redNumber);
            if(!flag){
                number[i] = redNumber;
                i++;
            }
        }
        int blueNumber = r.nextInt(16) + 1;
        number[6] = blueNumber;
        return number;
    }
    //判断红球号码是否重复
    public static boolean contains(int[] arr, int number){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == number){
                return true;
            }
        }
        return false;
    }
}
