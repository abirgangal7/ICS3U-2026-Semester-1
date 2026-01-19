package day6;

public class StringExamples {
    public static void main(String[] args) {
        String s1 = new String("Hello");
        String s2 = new String("Hello");
        String s3 = "Hello";
        String s4 = "Hello";

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s3 == s4);

        System.out.println(s1.equals(s2)); //this. method name(Parameters)
        System.out.println(s2.equals(s4));

        System.out.println(s1.length());//5 characters
        String s5 = "ell";
        String s6 = "E";

        System.out.println("alphabetsoup");
        String mystery = "mrdelauries is my king and my goat";
        System.out.println(mystery.substring(mystery.length()-1, mystery.length()));
        System.out.println("alphabet soup".substring(8));
        


    }
}
