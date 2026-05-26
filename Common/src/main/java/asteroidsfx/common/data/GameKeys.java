package asteroidsfx.common.data;

import java.util.EnumMap;

public class GameKeys {
    public enum Key {
        UP,
        LEFT,
        RIGHT,
        SPACE
    }

    private final EnumMap<Key, Boolean> keys = new EnumMap<>(Key.class);
    private final EnumMap<Key, Boolean> pkeys = new EnumMap<>(Key.class);

    public void update() {
        for (Key key : Key.values()) {
            pkeys.put(key, keys.getOrDefault(key, false));
        }
    }

    public void setKey(Key key, boolean isPressed) {
        keys.put(key, isPressed);
    }

    public boolean isDown(Key key) {
        return keys.getOrDefault(key, false);
    }

    public boolean isPressed(Key key) {
        return isDown(key) && pkeys.getOrDefault(key, true);
    }
}
