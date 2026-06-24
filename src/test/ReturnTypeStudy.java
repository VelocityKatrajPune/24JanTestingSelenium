package test;

public class ReturnTypeStudy {
    public static void main(String[] args) {
        addition();
        //  System.out.println(addition());
        //System.out.println(addition1());
        int result = addition1();
        System.out.println(info().toLowerCase());

    }

    public static void addition() {
        //nothing
        int sum = 1 + 2;
        System.out.println(sum);
    }

    public static int addition1() {
        int sum = 1 + 20;
        //System.out.println(sum);
        return sum;
    }

    public static String info()
    {
        String t="My Name is Test";
        return t;
    }


}
