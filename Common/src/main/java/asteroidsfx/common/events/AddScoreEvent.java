package asteroidsfx.common.events;

import org.springframework.context.ApplicationEvent;

public class AddScoreEvent extends ApplicationEvent {
    private final int scoreToAdd;

    public AddScoreEvent(Object source, int scoreToAdd) {
        super(source);
        this.scoreToAdd = scoreToAdd;
    }

    public int getScoreToAdd() {
        return scoreToAdd;
    }
}
