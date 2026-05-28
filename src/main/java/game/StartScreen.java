package game;

import bagel.Font;
import bagel.Input;
import bagel.Keys;

import static game.ShadowAliens.gameProps;
/**
 * Represents the start screen shown
 * before gameplay begins.
 * Displays game instructions and start controls.
 */
public class StartScreen implements Screen {

    private final ShadowAliens game;
    private final Player player;

    private final Font titleFont;
    private final Font instructionFont;

    private final String titleText;
    private final double titleY;

    private final String[] instructions;
    private final double instructionsStartY;
    private final double rowGap;
    /**
     * Creates the start screen and initialises
     * all title and instruction UI elements.
     *
     * @param game main game controller
     * @param player player object displayed on the screen
     */
    public StartScreen(ShadowAliens game, Player player) {
        this.game = game;
        this.player = player;

        titleText = gameProps.getProperty("start.title.text");
        titleFont = new Font(
                gameProps.getProperty("text.font"),
                Integer.parseInt(gameProps.getProperty("start.title.size"))
        );
        titleY = Double.parseDouble(gameProps.getProperty("start.title.posY"));

        instructionFont = new Font(
                gameProps.getProperty("text.font"),
                Integer.parseInt(gameProps.getProperty("text.size"))
        );

        instructions = gameProps.getProperty("start.instructionsList.text").split(",");
        instructionsStartY = Double.parseDouble(
                gameProps.getProperty("start.instructionsList.startPosY")
        );
        rowGap = Double.parseDouble(
                gameProps.getProperty("start.instructionsList.rowGap")
        );
    }

    /**
     * Updates the start screen, including
     * UI rendering, player movement,
     * and battle start input.
     *
     * @param input keyboard input for the current frame
     */
    @Override
    public void update(Input input) {
        player.update(input, ShadowAliens.timeScale);
        player.draw();

        drawCentered(titleFont, titleText, titleY);

        for (int i = 0; i < instructions.length; i++) {
            drawCentered(
                    instructionFont,
                    instructions[i],
                    instructionsStartY + i * rowGap
            );
        }

        if (input.wasPressed(Keys.SPACE)) {
            game.startBattle();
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