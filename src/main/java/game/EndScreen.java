package game;

import bagel.Font;
import bagel.Input;
import bagel.Keys;

import static game.ShadowAliens.gameProps;

/**
 * Represents the end screen shown after
 * the player wins or loses the game.
 * Handles end game UI rendering and restart behavior.
 */
public class EndScreen implements Screen {

    private final ShadowAliens game;
    private final Player player;

    private final boolean win;

    private final Font titleFont;
    private final Font textFont;

    private final String titleText;
    private final double titleY;

    private final String[] instructions;
    private final double instructionsStartY;
    private final double rowGap;

    /**
     * Creates the end screen shown after the player
     * wins or loses the game.
     *
     * @param game main game controller
     * @param player player object shared between screens
     * @param win whether the player won the game
     */
    public EndScreen(ShadowAliens game, Player player, boolean win) {
        this.game = game;
        this.player = player;
        this.win = win;

        String prefix = win ? "end.win" : "end.lose";

        titleText = gameProps.getProperty(prefix + ".text");

        titleFont = new Font(gameProps.getProperty("text.font"),
                Integer.parseInt(gameProps.getProperty(prefix + ".size")));

        textFont = new Font(gameProps.getProperty("text.font"),
                Integer.parseInt(gameProps.getProperty("text.size")));

        titleY = Double.parseDouble(gameProps.getProperty(prefix + ".posY"));

        instructions = gameProps.getProperty("end.instructionsList.text").split(",");

        instructionsStartY = Double.parseDouble(gameProps.getProperty("end.instructionsList.startPosY"));

        rowGap = Double.parseDouble(gameProps.getProperty("end.instructionsList.rowGap"));
    }

    /**
     * Updates the end screen state, including
     * player movement, UI rendering, and restart input.
     *
     * @param input keyboard input for the current frame
     */
    @Override
    public void update(Input input) {
        player.update(input, ShadowAliens.timeScale);
        player.draw();

        drawCentered(titleFont, titleText, titleY);

        for (int i = 0; i < instructions.length; i++) {

            drawCentered(textFont, instructions[i], instructionsStartY + i * rowGap);
        }

        if (input.wasPressed(Keys.SPACE)) {
            game.restartGame();
        }
    }

    /**
     * Draws the given text centered horizontally
     * at the specified y-coordinate.
     *
     * @param font font used for drawing
     * @param text text to display
     * @param y y-coordinate of the text
     */
    private void drawCentered(Font font, String text, double y) {
        double x = (ShadowAliens.screenWidth - font.getWidth(text)) / 2.0;
        font.drawString(text, x, y);
    }
}