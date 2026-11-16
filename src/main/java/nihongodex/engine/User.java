package nihongodex.engine;

import java.time.LocalDate;

public class User {
    private static String NAME;
    private static LocalDate startingDate;
    private static int streak;
    private static int wordCount;

    public User(String name) {
        NAME = NAME;
        startingDate = LocalDate.now();
        streak = 0;
        wordCount = 0;
    }

    public static String getNAME() {
        return NAME;
    }
    public static void setNAME(String NAME) {
        User.NAME = NAME;
    }
    public static LocalDate getStartingDate(){
        return User.startingDate;
    }
    public static int getStreak(){
        return User.streak;
    }
    public static void setStreak(int i){
        User.streak = i;
    }
    public static int getWordCount(){
        return User.wordCount;
    }
    public static void setWordCount(int i){
        User.wordCount = i;
    }
}
