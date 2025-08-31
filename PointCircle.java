import java.util.Scanner;

public class PointCircle {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("请输入一个点(x,y)");
    System.out.print("x=");
    double x = sc.nextDouble();
    System.out.print("y=");
    double y = sc.nextDouble();
    System.out.println(pointInCircle(x, y));
    }
    //要求：提示用户输入一个点(x,y),然后检查这个点是否在以原点(0,0)为圆心、半径为10的圆内；
    //1.让用户输入点坐标
    //2.计算点到圆心的距离
    public static String pointInCircle(double x, double y) {
        double distance = Math.sqrt(x*x+y*y);
        if(distance<10) {
            return "("+x+","+y+")" + "是圆内一点";
        } else if(distance==10) {
            return "("+x+","+y+")" + "是圆上一点";
        }else {
            return "("+x+","+y+")" + "是圆外一点";
        }
    }
}
