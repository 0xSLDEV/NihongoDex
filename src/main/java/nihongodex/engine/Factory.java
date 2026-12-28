package nihongodex.engine;

import com.moji4j.MojiConverter;
import com.moji4j.MojiDetector;
import nihongodex.engine.characters.Kana;

import java.util.ArrayList;
import java.util.Scanner;

public class Factory {
    public static Flashcard createFlashcard(Scanner sc){
        IO.print("Veuillez entrer le mot en kanji/kana: ");
        String japanese = sc.nextLine();
        IO.print("Veuillez entrer la transcription en romaji: ");
        String romaji = sc.nextLine();
        IO.print("Veuillez entrer la traduction en français: ");
        String french = sc.nextLine();
        if(needsKana(japanese)){
            IO.print("Présence de kanji détectée. Veuillez entrer une transcription en hiragana/katakana: ");
            String kana = sc.nextLine();
            return new Flashcard(japanese, kana, romaji, french, 0);
        }
        return new Flashcard(japanese, romaji, french, 0);
    }

    private static boolean needsKana(String input){
        char[] inputTab = input.toCharArray();
        for(char c: inputTab){
            if(Character.UnicodeBlock.of(c) == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) return true;
        }
        return false;
    }

    public static Kana[] generateBigHiragana() {
        return new Kana[]{
                new Kana('あ', "a", false),
                new Kana('い', "i", false),
                new Kana('う', "u", false),
                new Kana('え', "e", false),
                new Kana('お', "o", false),
                new Kana('か', "ka", false),
                new Kana('き', "ki", false),
                new Kana('く', "ku", false),
                new Kana('け', "ke", false),
                new Kana('こ', "ko", false),
                new Kana('さ', "sa", false),
                new Kana('し', "shi", false),
                new Kana('す', "su", false),
                new Kana('せ', "se", false),
                new Kana('そ', "so", false),
                new Kana('た', "ta", false),
                new Kana('ち', "chi", false),
                new Kana('つ', "tsu", true),
                new Kana('て', "te", false),
                new Kana('と', "to", false),
                new Kana('な', "na", false),
                new Kana('に', "ni", false),
                new Kana('ぬ', "nu", false),
                new Kana('ね', "ne", false),
                new Kana('の', "no", false),
                new Kana('は', "ha", false),
                new Kana('ひ', "hi", false),
                new Kana('ふ', "fu", false),
                new Kana('へ', "he", false),
                new Kana('ほ', "ho", false),
                new Kana('ま', "ma", false),
                new Kana('み', "mi", false),
                new Kana('む', "mu", false),
                new Kana('め', "me", false),
                new Kana('も', "mo", false),
                new Kana('や', "ya", true),
                new Kana('ゆ', "yu", true),
                new Kana('よ', "yo", true),
                new Kana('ら', "ra", false),
                new Kana('り', "ri", false),
                new Kana('る', "ru", false),
                new Kana('れ', "re", false),
                new Kana('ろ', "ro", false),
                new Kana('わ', "wa", false),
                new Kana('を', "wo", false),
                new Kana('ん', "n", false)
        };
    }
    public static Kana[] generateHiraganaVariants() {
        return new Kana[]{
                new Kana('が', "ga", false),
                new Kana('ぎ', "gi", false),
                new Kana('ぐ', "gu", false),
                new Kana('げ', "ge", false),
                new Kana('ご', "go", false),
                new Kana('だ', "da", false),
                new Kana('ぢ', "ji", false),
                new Kana('づ', "zu", false),
                new Kana('で', "de", false),
                new Kana('ど', "do", false),
                new Kana('ざ', "za", false),
                new Kana('じ', "zi", false),
                new Kana('ず', "zu", false),
                new Kana('ぜ', "ze", false),
                new Kana('ぞ', "zo", false),
                new Kana('ば', "ba", false),
                new Kana('び', "bi", false),
                new Kana('ぶ', "bu", false),
                new Kana('べ', "be", false),
                new Kana('ぼ', "bo", false),
                new Kana('ぱ', "pa", false),
                new Kana('ぴ', "pi", false),
                new Kana('ぷ', "pu", false),
                new Kana('ぺ', "pe", false),
                new Kana('ぽ', "po", false)
        };
    }
    public static ArrayList<Flashcard> initializeDefaultFlashcards(){
        ArrayList<Flashcard> r = new ArrayList<>();
        r.add(new Flashcard("車", "kuruma", "voiture", 0));
        r.add(new Flashcard("電車", "densha", "train", 0));
        r.add(new Flashcard("バス", "basu", "bus", 0));
        r.add(new Flashcard("飛行機", "hikouki", "avion", 0));
        return r;
    }
}
