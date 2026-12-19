package nihongodex.engine.characters;

public class Kana implements Character{
    private final char symbol;
    private final String romaji;
    private final boolean canBeSmall;

    public Kana(char symbol, String romaji, Boolean canBeSmall){
        this.symbol = symbol;
        this.romaji = romaji;
        this.canBeSmall = canBeSmall;
    }

    public char getSymbol(){
        return this.symbol;
    }
    public String getRomaji(){
        return this.romaji;
    }
    public boolean isCanBeSmall(){
        return this.canBeSmall;
    }
}