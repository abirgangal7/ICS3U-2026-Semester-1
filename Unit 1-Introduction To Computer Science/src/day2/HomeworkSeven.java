package day2;

public class HomeworkSeven {
    public static void main(String[] args) {
        double movieTicket = 12.50;
        double totalPrice = movieTicket * 4;
        double serviceFee = (totalPrice * 0.15);
        double finalPrice = totalPrice + serviceFee;
        System.out.print("$");
        System.out.print(finalPrice);
    }
}
