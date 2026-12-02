public class AppTest {
    public static void main(String[] args) {
        int a=10;
        int b=200;
        int sum=a+b;
        System.out.println("Testing Java Application");
        System.out.println("value of a:" + a);
        System.out.println("value of b:" + b);
        System.out.println("Calculated sum: " + sum);
        if(sum==30){
            System.out.println("Test Passed");
        } else {
            throw new RuntimeException("Test Failed");
        }
    }
}
