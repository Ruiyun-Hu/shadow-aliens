package game;

import bagel.Input;

/**
 * Represents a game screen state.
 * All screen types must implement update behaviour.
 */
public interface Screen {
    void update(Input input);
}