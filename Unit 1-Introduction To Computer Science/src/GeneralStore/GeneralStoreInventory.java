package GeneralStore;

public class GeneralStoreInventory 
{
    public static void main(String[] args) 
    {
        int chickenFeedBags = 200;
        int gardeningShovels = 42;
        int ductTape = 27;
        int toothpaste = 18;
        int lightBulbs = 150;
        int sunglasses = 38;

        System.out.print("Bags of Chicken Feed = ");
        System.out.println(chickenFeedBags);
        System.out.print("Gardening Shovels = ");
        System.out.println(gardeningShovels);
        System.out.print("Duct Tape = ");
        System.out.println(ductTape);
        System.out.print("Toothpaste = ");
        System.out.println(toothpaste);
        System.out.print("Light Bulbs = ");
        System.out.println(lightBulbs);
        System.out.print("Sunglasses = ");
        System.out.println(sunglasses);
      
        System.out.print ("Total Sunglasses, Toothpaste and Light Bulbs = ");
        int total = sunglasses + toothpaste + lightBulbs;
        System.out.println(total);
    }
	
}
