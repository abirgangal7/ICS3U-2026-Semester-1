package day3;

public class Main2 {
    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 999.99, 5);
        Product headphones = new Product ("Headphones", 199.99, 10);
        Customer alice = new Customer ("Alice", 1200.00);
        Cart cart = new Cart();
        alice.addToCart(laptop);
        alice.addToCart(headphones);
        alice.getCart(cartContents);
        System.out.println(cartContents);


    }
}
i