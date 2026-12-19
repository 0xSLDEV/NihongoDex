package nihongodex.engine.characters;

import java.util.ArrayList;

public class Kanji implements Character {
    private final ArrayList<String> lectures;
    private final char character;

    public Kanji(String lecture, char signe){
        this.lectures = new ArrayList<>();
        this.lectures.add(lecture);
        this.character = signe;
    }

    public void addLecture(String lecture){
        this.lectures.add(lecture);
    }

    public char getSymbol(){
        return this.character;
    }
}