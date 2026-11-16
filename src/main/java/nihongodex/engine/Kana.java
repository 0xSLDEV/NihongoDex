package nihongodex.engine;

public class Kana implements Character{
    private final String symbol;
    private final String romaji;
    private final boolean canBeSmall;

    public Kana(String symbol, String romaji, Boolean canBeSmall){
        this.symbol = symbol;
        this.romaji = romaji;
        this.canBeSmall = canBeSmall;
    }

    public String getSymbol(){
        return this.symbol;
    }
    public String getRomaji(){
        return this.romaji;
    }
    public boolean isCanBeSmall(){
        return this.canBeSmall;
    }
}
