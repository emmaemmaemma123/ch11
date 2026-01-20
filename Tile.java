package ch11;
public class Tile{
    private char letter;
    private int value;
    
    public Tile(){
        this.letter='a';
        this.value=1;
    }
    public Tile(char letter, int value){
        this.letter=letter;
        this.value=value;
    }
    public char getLetter(){
        return letter;
    }
    public int getValue(){
        return value;
    }
    public void setLetter(){
        this.letter=letter;
    }
    public void setValue(){
        this.value=value;
    }
    public String toString(){
        return "Letter: " + this.letter + " Value: " + this.value;
    }
    public boolean equals(Tile that){
        return this.letter==that.letter && this.value==that.value;
    }
    public static void printTile(Tile t){
        System.out.println(t.getLetter());
        System.out.println(t.getValue());
    }
    public static void main (String [] args){
        Tile tile = new Tile('z',10);
        printTile(tile);
    }
}