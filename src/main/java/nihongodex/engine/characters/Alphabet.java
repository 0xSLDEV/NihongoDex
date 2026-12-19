package nihongodex.engine.characters;

import nihongodex.engine.Factory;

import java.util.Random;

public final class Alphabet {
    public static final Kana[] HIRAGANA_BIGKANA = Factory.generateBigHiragana();
    public static final Kana[] HIRAGANA_ACCENTS = Factory.generateHiraganaVariants();

    public Kana tirerHiragana(){
        Random r = new Random();
        return HIRAGANA_BIGKANA[r.nextInt(HIRAGANA_BIGKANA.length)];
    };
}

