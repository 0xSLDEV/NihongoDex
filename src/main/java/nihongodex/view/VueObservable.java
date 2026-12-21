package nihongodex.view;

import nihongodex.engine.Flashcard;

import java.util.List;

public interface VueObservable {
    public void update(List<Flashcard> cardList);
}
