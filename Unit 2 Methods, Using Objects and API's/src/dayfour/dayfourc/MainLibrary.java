package dayfour.dayfourc;

public class MainLibrary {
public static void main(String[] args) {
        Book book1 = new Book("Wonder", "R.J. Palacio", 310);
        LibraryCard card1 = new LibraryCard("Madison");
        System.out.println(book1.getSummary());
        card1.checkOutBook(book1);
        card1.checkOutBook(book1);
        System.out.println(card1.getStatus());
        System.out.println(card1.getLastBookTitle());
        Book book2 = new Book("Hatchet", "Gary Paulsen", 192);
        LibraryCard card2 = new LibraryCard("Avery");
        card2.checkOutBook(book2);
        System.out.println(card2.getStatus());
        System.out.println(card2.getLastBookTitle());

    }
}
