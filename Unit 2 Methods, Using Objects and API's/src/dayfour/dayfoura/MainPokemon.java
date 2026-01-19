package dayfour.dayfoura;

public class MainPokemon {
    public static void main(String[] args) {
        Pokemon pickachu = new Pokemon ("Pickachu", 12, 35);
        Item potion = new Item ("Potion", 20);
        Trainer ash = new Trainer ("Ash", pickachu);
        System.out.println(ash.getName());
        System.out.println(ash.getPartnerStatus());
        System.out.println(potion.getInfo());
        ash.useItem(potion);
        System.out.println(ash.getPartnerStatus());
        Pokemon charmander = new Pokemon ("Charmander", 10, 28);
        Trainer brock = new Trainer ("Brock", charmander);
        System.out.println(brock.getPartnerStatus());
        brock.useItem(potion);
        System.out.println(brock.getPartnerStatus());
    }
}
