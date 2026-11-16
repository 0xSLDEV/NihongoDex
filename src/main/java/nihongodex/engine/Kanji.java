package nihongodex.engine;

import java.util.ArrayList;

public class Kanji implements Character {
    private final ArrayList<String> lectures;
    private final String character;

    public Kanji(String lecture, String signe){
        this.lectures = new ArrayList<>();
        this.lectures.add(lecture);
        this.character = signe;
    }

    public void addLecture(String lecture){
        this.lectures.add(lecture);
    }

    public String getSymbol(){
        return this.character;
    }
}