package game;

public class Screen {
    private boolean pause = false;
    public Screen() {}
    public void screenPause() {
        pause = true;
    }
    public void screenBattle() {
        pause = false;
    }
    public boolean screenGetter() {
        return pause;
    }
}
