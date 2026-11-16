package nihongodex.engine;

public class Word {
    private String word;
    private String translation;
    private String romaji;

    public Word(String word, String translation, String romaji){
        this.word = word;
        this.translation = translation;
        this.romaji = romaji;
    }

    public Word generateRandomWord(int start, int end){
        String content = "";
        String romaji = "";

        for(int cpt = start; cpt < end; cpt++){

        }
    }
}
