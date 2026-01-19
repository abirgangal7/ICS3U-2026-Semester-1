package day5;

public class RandomExamples {
    public static void main(String[] args) {
        //System.out.println(Math.random());
      //  for (int i = 0; i < 1000; i++) {
           // int num = (int) (Math.random() * 10) + 1;
           // System.out.println(num);
        int lowerBound = 8;
        int upperBound = 12;
         for (int i = 0; i < 1000; i++) {
            int num = (int) (Math.random() * (upperBound - lowerBound + 1)) + lowerBound;
            System.out.println(num);

    }
}
