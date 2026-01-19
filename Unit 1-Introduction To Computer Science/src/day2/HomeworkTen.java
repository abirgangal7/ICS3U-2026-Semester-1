package day2;

public class HomeworkTen {
    public static void main(String[] args) {
        int number = 183;
        int equation = number % 7;
        System.out.println(equation);
        if (equation > 0)
            System.out.println("Not divisible");
        else
            System.out.println("Divisible");
    }
}
