package day1;

public class Die {
    private int face;
    private int numFaces;
    public Die(){
        new Die(6);
    }

    public Die (int numSides){
        numFaces = numSides;
        face = (int) (Math.random()*numFaces) + 1;

    }

    public void roll(){
        face = (int) (Math.random()*numFaces) + 1;
    }
    public int getFace(){
        return face;
    }
    public String toString(){
        return "" + face + "on a " + numFaces + "sided die";
    }
    public int compareTo(int other){
        return 0;
    }
    public int compareTo(Die other){
        return this.face - other.face;
    }
}
