package day5;

public class MathExamples {
    public static void main(String[] args) {
        //cannot contruct a math object, constuctor is not visable, EVERYTHING in the math class is static and belongs to the CLASS. Math m = new Math();
       // System.out.println(Math.PI);
        //System.out.println(Math.abs(-7));
       // System.out.println(Math.abs(-9.4));
       // System.out.println(Math.sqrt(2.0));
        int x1 = -1;
        int y1 = 3;
        int x2 = 3;
        int y2 = 7;
        System.out.println(Math.sqrt(Math.pow(x2-x1, 2) + Math.pow (y2-y1, 2)));



    }
}
