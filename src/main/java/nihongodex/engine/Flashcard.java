package nihongodex.engine;

import java.io.Serializable;
import java.util.Objects;
import java.util.Scanner;

public class Flashcard implements Serializable {
    private final String japanese;
    private final String kana;
    private final String romaji;
    private final String french;
    private final int repetitions;

    public Flashcard(String japanese, String kana, String romaji, String french, int repetitions){
        this.japanese = japanese;
        this.kana = kana;
        this.romaji = romaji;
        this.french = french;
        this.repetitions = repetitions;
    }

    public Flashcard(String japanese, String romaji, String french, int repetitions){
        this(japanese, "", romaji, french, repetitions);
    }
    public Flashcard(String japanese, String romaji, String french){
        this(japanese, romaji, french, 0);
    }
    public Flashcard(String japanese, String kana, String romaji, String french){
        this(japanese, kana, romaji, french, 0);
    }

    public String getFrench() {
        return french;
    }
    public String getRomaji() {
        return romaji;
    }
    public String getKana() {
        return kana;
    }
    public String getJapanese() {
        return japanese;
    }
    public int getRepetitions() {
        return repetitions;
    }

    @Override
    public String toString() {
        return "Flashcard [ " + this.japanese + " (" + this.kana + ")" + this.romaji + " -> " + this.french + "; " + this.repetitions + " fois]\n";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Flashcard flashcard = (Flashcard) o;
        return repetitions == flashcard.repetitions && Objects.equals(japanese, flashcard.japanese) && Objects.equals(romaji, flashcard.romaji) && Objects.equals(french, flashcard.french);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(japanese);
        result = 31 * result + Objects.hashCode(romaji);
        result = 31 * result + Objects.hashCode(french);
        result = 31 * result + repetitions;
        return result;
    }
}
