package game;

import bagel.AbstractGame;
import bagel.Input;
import bagel.Keys;
import bagel.Window;

import java.util.Properties;

/**
 * Main game class for Shadow Aliens.
 * Handles global game configuration,
 * screen state transitions, and global input.
 */
public class ShadowAliens extends AbstractGame {

    public static int screenWidth;
    public static int screenHeight;
    public static double timeScale;
    public static Properties gameProps;

    private Player player;

    private Screen currentScreen;
    private StartScreen startScreen;
    private BattleScreen battleScreen;
    private PauseScreen pauseScreen;
    private EndScreen endScreen;

    /**
     * Creates the game window, loads global settings,
     * and initialises the player and screens.
     *
     * @param gameProps properties containing game configuration
     */
    public ShadowAliens(Properties gameProps) {
        super(Integer.parseInt(gameProps.getProperty("window.width")),
                Integer.parseInt(gameProps.getProperty("window.height")),
                "Shadow Aliens");

        ShadowAliens.gameProps = gameProps;

        screenWidth = Integer.parseInt(gameProps.getProperty("window.width"));
        screenHeight = Integer.parseInt(gameProps.getProperty("window.height"));

        String[] colour = gameProps.getProperty("background.colour").split(",");
        Window.setClearColour(
                Double.parseDouble(colour[0]),
                Double.parseDouble(colour[1]),
                Double.parseDouble(colour[2]));

        timeScale = 1;

        initialisePlayer();
        initialiseScreens();

        currentScreen = startScreen;
    }

    /**
     * Creates the shared player object used
     * across all screen states.
     */
    private void initialisePlayer() {
        player = new Player(
                screenWidth / 2.0,
                Integer.parseInt(gameProps.getProperty("player.posY")),
                Double.parseDouble(gameProps.getProperty("player.speed")),
                Integer.parseInt(gameProps.getProperty("player.initialLives")),
                gameProps.getProperty("player.image"),
                Double.parseDouble(gameProps.getProperty("projectile.movementSpeed")),
                gameProps.getProperty("projectile.image"),
                Integer.parseInt(gameProps.getProperty("player.shootCooldown")),
                gameProps.getProperty("invincibility.image"));
    }

    /**
     * Creates all screen objects used by the game.
     */
    private void initialiseScreens() {
        startScreen = new StartScreen(this, player);
        battleScreen = new BattleScreen(this, player);
        pauseScreen = new PauseScreen(player);
        endScreen = null;
    }

    /**
     * Updates the current screen and handles
     * global keyboard input.
     *
     * @param input keyboard input for the current frame
     */
    @Override
    protected void update(Input input) {
        handleGlobalInput(input);

        currentScreen.update(input);
    }

    /**
     * Handles global input commands such as timescale,
     * restart, invincibility toggle, and pause switching.
     *
     * @param input keyboard input for the current frame
     */
    private void handleGlobalInput(Input input) {
        if (input.wasPressed(Keys.G)) {
            if (timeScale < 1) {
                timeScale = 1.0 / ((1.0 / timeScale) - 1);
            }
            else {
                timeScale += 1;
            }
        }

        if (input.wasPressed(Keys.F)) {
            if (timeScale <= 1) {
                timeScale = 1.0 / ((1.0 / timeScale) + 1);
            }
            else {
                timeScale -= 1;
            }
        }

        if (input.wasPressed(Keys.R)) {
            resetGame();
        }

        if (input.wasPressed(Keys.I)) {
            player.switchInvincibility();
        }

        if (input.wasPressed(Keys.ESCAPE)) {
            if (currentScreen == battleScreen) {
                currentScreen = pauseScreen;
            } else if (currentScreen == pauseScreen) {
                currentScreen = battleScreen;
            }
        }
    }

    /**
     * Switches the game to the battle screen.
     */
    public void startBattle() {
        currentScreen = battleScreen;
    }

    /**
     * Switches the game to the end screen.
     *
     * @param win whether the player won the game
     */
    public void endGame(boolean win) {
        endScreen = new EndScreen(this, player, win);
        currentScreen = endScreen;
    }

    /**
     * Restarts the game directly from the battle screen.
     */
    public void restartGame() {
        timeScale = 1;

        player.reset();
        battleScreen.reset();

        currentScreen = battleScreen;
    }

    /**
     * Resets the game and returns to the start screen.
     */
    public void resetGame() {
        timeScale = 1;

        player.reset();
        battleScreen.reset();

        currentScreen = startScreen;
    }

    public Player getPlayer() {
        return player;
    }

    /**
     * Starts the game using the configured game data file.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Properties gameProps = IOUtils.readPropertiesFile(
                System.getProperty("gameData")
        );

        ShadowAliens game = new ShadowAliens(gameProps);
        game.run();
    }
}