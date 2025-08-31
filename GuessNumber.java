import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        int val = (int)(Math.random()*100)+1;
        System.out.println("数字已生成");
        Scanner sc = new Scanner(System.in);
        int  num;
        System.out.println("开始猜测");
     do{     num =sc.nextInt();
         System.out.println("请输入你猜测的数字（1-100）：");
        System.out.println("你给出的数字为："+num);}
     while(guessNumber(num, val));
    }
    //要求：随机生成1个在1-100间数字，提示用户猜测，猜大提示猜的数字太大了，猜小猜的数字太小了，直到猜中结束游戏。
    public static boolean guessNumber(int num, int val) {
        if (num > val) {
            System.out.println("猜的数字太大了");
            return true;
        } else if (num < val) {
            System.out.println("猜的数字太小了");
            return true;
        } else {
            System.out.println("恭喜你，猜对了！");
            return false;
        }
    }
}
