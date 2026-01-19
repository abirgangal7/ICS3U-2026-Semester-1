package dayfour.dayfourb;

public class MainFantasy {
    public static void main(String[] args) {
        Weapon ironBlade = new Weapon ("Iron Blade", 15);
        Monster goblin = new Monster ("Goblin", 50);
        Player zara = new Player ("Zara", ironBlade);
        System.out.println(ironBlade.getInfo());
        zara.attack(goblin);
        System.out.println(goblin.getStatus());
        Weapon shadowBow = new Weapon ("Shadow Bow", 15);
        Player kai = new Player ("Kai", shadowBow);
        Monster slime = new Monster ("Slime", 40);
        kai.attack(slime);
        System.out.println(slime.getStatus());
        System.out.println(kai.getWeaponInfo());
    }
}
