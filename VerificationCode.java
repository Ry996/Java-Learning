public class VerificationCode {
    public static void main(String[] args) {
        System.out.println(getCode(10));

    }
    // 验证码需求：
    //开发一个程序，可以生成指定位数的验证码，验证码每位可以是数字或者大小写字母。
    // 1. 定义一个方法，返回值为String，参数有int型
    // 2. 在方法中生成随机数，用random，用0/1/2获取0-9，a-z，A-Z
    // 3. 循环生成验证码
    public static String getCode(int n){
        String code ="";
        for (int i = 0; i < n; i++) {
            int type =(int)(Math.random()*3);
            switch(type){
                case 0:
                    int num1 =(int)(Math.random()*10);
                    code+= num1;
                    break;
                case 1:
                    int num2=(int)(Math.random()*26+'A');
                    char ch1=(char) num2;
                    code+=ch1;
                    break;
                case 2:
                    int num3=(int)(Math.random()*26+'a');
                    char ch2=(char) num3;
                    code+=ch2;
                    break;
            }
        }
        return code;
    }
}