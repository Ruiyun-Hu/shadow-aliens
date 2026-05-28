package game;

import bagel.Font;
import bagel.Input;


import static game.ShadowAliens.gameProps;
import static game.ShadowAliens.timeScale;

/**
 * Represents the pause screen shown when
 * the game is temporarily paused.
 * Displays controls and current timescale information.
 */
public class PauseScreen implements Screen {
    private final Player player;

    private final Font titleFont;
    private final Font textFont;

    private final String titleText;
    private final double titleY;

    private final String[] controls;
    private final double controlsStartY;
    private final double rowGap;

    private final String timescaleText;
    private final double timescaleX;
    private final double timescaleY;

    /**
     * Creates the pause screen and initialises
     * all pause UI elements and text resources.
     *
     * @param player player object displayed during pause
     */
    public PauseScreen(Player player) {
        this.player = player;

        titleText = gameProps.getProperty("pausedTitle.text");

        titleFont = new Font(gameProps.getProperty("text.font"),
                Integer.parseInt(gameProps.getProperty("pausedTitle.size")));

        textFont = new Font(gameProps.getProperty("text.font"),
                Integer.parseInt(gameProps.getProperty("text.size")));

        titleY = Double.parseDouble(gameProps.getProperty("pausedTitle.posY"));

        controls = gameProps.getProperty("controlsList.text").split(",");

        controlsStartY = Double.parseDouble(gameProps.getProperty("controlsList.startPosY"));

        rowGap = Double.parseDouble(gameProps.getProperty("controlsList.rowGap"));

        timescaleText = gameProps.getProperty("timescale.text");

        String[] pos = gameProps.getProperty("timescale.pos").split(",");

        timescaleX = Double.parseDouble(pos[0]);
        timescaleY = Double.parseDouble(pos[1]);
    }

    /**
     * Updates the pause screen and draws
     * pause UI elements and timescale information.
     *
     * @param input keyboard input for the current frame
     */
    @Override
    public void update(Input input) {
        player.draw();

        drawCentered(titleFont, titleText, titleY);

        for (int i = 0; i < controls.length; i++) {
            drawCentered(textFont, controls[i], controlsStartY + i * rowGap);
        }
        if (ShadowAliens.timeScale >= 1) {
            textFont.drawString(timescaleText + " " + (int)ShadowAliens.timeScale,
                    timescaleX, timescaleY);
        } else {
            textFont.drawString(timescaleText + "1/" + (int)(1.0 / timeScale),
                    timescaleX, timescaleY);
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