package game;

import bagel.AbstractGame;
import bagel.Input;
import bagel.Keys;
import bagel.Font;
import bagel.Image;
import bagel.Window;

import java.util.Properties;

public class ShadowAliens extends AbstractGame {

    public static int screenWidth;
    public static int screenHeight;
    private String[] c;

    private static Properties gameProps;

    private Player player;

    private Enemy[] enemies;
    private int enemyNumber;
    private int time = 0;

    private Explosion[] explosions;
    private int explosionNumber;

    private Screen screenState;


    private Font defaultFont;
    private Font pauseTitleFont;

    private String pausedTitleText;
    private double pausedTitlePosY;
    private int pausedTitleSize;

    private String[] controlsList;
    private double controlsStartPosY;
    private double controlsRowGap;

    private String timescaleText;
    private double timescaleX;
    private double timescaleY;

    private double timeScale;

    private String waveText;
    private double waveX;
    private double waveY;

    private String scoreText;
    private double scoreX;
    private double scoreY;
    private int score = 0;


    private Image lifeImage;
    private double lifeStartX;
    private double lifeStartY;
    private double lifeGap;

    private boolean isInvincible;

    public ShadowAliens(Properties gameProps) {
        super(
                Integer.parseInt(gameProps.getProperty("window.width")),
                Integer.parseInt(gameProps.getProperty("window.height")),
                "Shadow Aliens"
        );

        ShadowAliens.gameProps = gameProps;

        screenWidth = Integer.parseInt(gameProps.getProperty("window.width"));
        screenHeight = Integer.parseInt(gameProps.getProperty("window.height"));
        c = gameProps.getProperty("background.colour").split(",");
        Window.setClearColour(Double.parseDouble(c[0]),
                Double.parseDouble(c[1]),
                Double.parseDouble(c[2]));

        screenState = new Screen();
        isInvincible = false;

        timeScale = 1;

        player = new Player(
                screenWidth / 2.0,
                Integer.parseInt(gameProps.getProperty("player.posY")),
                Double.parseDouble(gameProps.getProperty("player.speed")),
                Integer.parseInt(gameProps.getProperty("player.initialLives")),
                gameProps.getProperty("player.image"),
                Double.parseDouble(gameProps.getProperty("projectile.movementSpeed")),
                gameProps.getProperty("projectile.image"),
                Integer.parseInt(gameProps.getProperty("player.shootCooldown"))
        );

        // Initialize the enemies based on the counts
        int count = 0;
        while (gameProps.getProperty("enemy." + count + ".posX") != null) {
            count++;
        }
        initEnemies();


        explosions = new Explosion[100];
        explosionNumber = 0;

        // Create the font used in the whole game
        defaultFont = new Font(
                gameProps.getProperty("text.font"),
                Integer.parseInt(gameProps.getProperty("text.size"))
        );

        pausedTitleText = gameProps.getProperty("pausedTitle.text");
        pausedTitleSize = Integer.parseInt(gameProps.getProperty("pausedTitle.size"));
        pausedTitlePosY = Double.parseDouble(gameProps.getProperty("pausedTitle.posY"));

        pauseTitleFont = new Font(
                gameProps.getProperty("text.font"),
                pausedTitleSize
        );

        controlsList = gameProps.getProperty("controlsList.text").split(",");
        controlsStartPosY = Double.parseDouble(gameProps.getProperty("controlsList.startPosY"));
        controlsRowGap = Double.parseDouble(gameProps.getProperty("controlsList.rowGap"));

        timescaleText = gameProps.getProperty("timescale.text");

        String[] timescalePos = gameProps.getProperty("timescale.pos").split(",");
        timescaleX = Double.parseDouble(timescalePos[0]);
        timescaleY = Double.parseDouble(timescalePos[1]);

        waveText = gameProps.getProperty("wave.text");
        String[] wavePos = gameProps.getProperty("wave.pos").split(",");
        waveX = Double.parseDouble(wavePos[0]);
        waveY = Double.parseDouble(wavePos[1]);

        scoreText = gameProps.getProperty("score.text");
        String[] scorePos = gameProps.getProperty("score.pos").split(",");
        scoreX = Double.parseDouble(scorePos[0]);
        scoreY = Double.parseDouble(scorePos[1]);

        lifeImage = new Image(gameProps.getProperty("playerLives.image"));
        String[] lifePos = gameProps.getProperty("playerLives.startPosition").split(",");
        lifeStartX = Double.parseDouble(lifePos[0]);
        lifeStartY = Double.parseDouble(lifePos[1]);
        lifeGap = Double.parseDouble(gameProps.getProperty("playerLives.gap"));
    }

    @Override
    protected void update(Input input) {
        if (player.getLives() <= 0) {
            System.exit(0);
        }

        if (input.wasPressed(Keys.G)) {
            timeScale += 1;
        }

        if (input.wasPressed(Keys.F)) {
            timeScale -= 1;
        }

        if (timeScale < 1) {
            timeScale = 1;
        }

        if (input.wasPressed(Keys.I)) {
            isInvincible = !isInvincible;
        }

        if (input.wasPressed(Keys.R)) {
            resetGame();
        }

        if (input.wasPressed(Keys.ESCAPE)) {
            // Prepare to switch between pause and battle based on
            // the condition now
            if (!screenState.screenGetter()) {
                screenState.screenPause();
            } else {
                screenState.screenBattle();
            }
        }
        if (screenState.screenGetter()) {
            updatePause(input, timeScale);
        } else {
            updateBattle(input, timeScale);
        }
    }

    // The pause screen only shows the current draw and the pause words
    private void updatePause(Input input, double timeScale) {
        double timescale = timeScale;
        drawSum();
        drawPauseWords(timescale);
    }

    // The battle screen runs everything
    private void updateBattle(Input input, double timeScale) {
        player.update(input, timeScale);
        // Time used to judge whether enemies should appear
        time++;

        for (int i = 0; i < enemyNumber; i++) {
            // If time reaches arrival time, create enemy
            if (!enemies[i].isAlive() && time == enemies[i].getArrivalTime()) {
                enemies[i].appear();
            }
        }
        for (int i = 0; i < enemyNumber; i++) {
            if (enemies[i].isAlive()) {
                enemies[i].update(timeScale);
            }
        }

        // Handle the question of collisions and the disappearance of enemies
        ProjectileEnemyCollision();
        PlayerEnemyCollision();
        EnemyOffScreen();

        // After collision, prepared to create explosion
        for (int i = 0; i < explosionNumber; i++) {
            explosions[i].update(timeScale);
        }
        // When the duration ends to 0, remove the explosions
        removeExplosions();
        // After updating all this, draw the picture of each item in the frame
        drawSum();
    }

    private void drawSum() {
        player.draw();
        for (int i = 0; i < enemyNumber; i++) {
            if (enemies[i].isAlive()) {
                enemies[i].draw();
            }
        }
        for (int i = 0; i < explosionNumber; i++) {
            explosions[i].draw();
        }
        drawLives();
        drawWave();
        drawScore();
    }

    private void drawPauseWords(double timescale) {
        double titleX = screenWidth / 2.0 - pauseTitleFont.getWidth(pausedTitleText) / 2.0;
        pauseTitleFont.drawString(pausedTitleText, titleX, pausedTitlePosY);


        for (int i = 0; i < controlsList.length; i++) {
            String line = controlsList[i].trim();
            double lineX = screenWidth / 2.0 - defaultFont.getWidth(line) / 2.0;
            double lineY = controlsStartPosY + i * controlsRowGap;
            defaultFont.drawString(line, lineX, lineY);
        }


        defaultFont.drawString(timescaleText + " " + (int) timescale, timescaleX, timescaleY);
    }

    private void ProjectileEnemyCollision() {

        Projectile[] projectiles = player.getProjectiles();
        int projectileNumber = player.getProjectileNumber();
        // Traverse each projectile and enemy to decide whether a collision happens
        for (int i = 0; i < projectileNumber; i++) {
            Projectile p = projectiles[i];

            for (int j = 0; j < enemyNumber; j++) {
                Enemy e = enemies[j];

                if (e.isAlive() && Collision(
                        p.getX(), p.getY(), p.getWidth(), p.getHeight(),
                        e.getX(), e.getY(), e.getWidth(), e.getHeight()
                )) {
                    p.setOutOfScreen(true);
                    e.destroyed();
                    score++;
                    explosionHappen(e.getX(), e.getY());
                    break;
                }
            }
        }
    }

    private void PlayerEnemyCollision() {
        for (int i = 0; i < enemyNumber; i++) {
            Enemy e = enemies[i];

            if (e.isAlive() && Collision(
                    player.getX(), player.getY(), player.getWidth(), player.getHeight(),
                    e.getX(), e.getY(), e.getWidth(), e.getHeight()
            )) {
                if (!isInvincible) {
                    player.loseLife();
                }
                e.destroyed();
            }
        }
    }

    private void EnemyOffScreen() {
        for (int i = 0; i < enemyNumber; i++) {
            if (enemies[i].isAlive() && enemies[i].outOfScreen()) {
                enemies[i].destroyed();
            }
        }
    }

    // Find the four sides of the two images and judge collided if overlap happens
    // in any of the two edges
    private boolean Collision(double x1, double y1, double w1, double h1,
                                double x2, double y2, double w2, double h2) {
        double left1 = x1 - w1 / 2.0;
        double right1 = x1 + w1 / 2.0;
        double top1 = y1 - h1 / 2.0;
        double bottom1 = y1 + h1 / 2.0;

        double left2 = x2 - w2 / 2.0;
        double right2 = x2 + w2 / 2.0;
        double top2 = y2 - h2 / 2.0;
        double bottom2 = y2 + h2 / 2.0;

        return right1 >= left2 && right2 >= left1 && bottom1 >= top2 && bottom2 >= top1;
    }

    private void explosionHappen(double x, double y) {
        if (explosionNumber< explosions.length) {
            explosions[explosionNumber] = new Explosion(x, y,
                    gameProps.getProperty("explosion.image"),
                    Integer.parseInt(gameProps.getProperty("explosion.duration")));
            explosionNumber++;
        }
    }

    private void removeExplosions() {
        int i = 0;
        while (i < explosionNumber) {
            if (!explosions[i].Existed()) {
                explosions[i] = explosions[explosionNumber - 1];
                explosionNumber--;
            } else {
                i++;
            }
        }
    }

    private void drawLives() {
        int lives = player.getLives();

        for (int i = 0; i < lives; i++) {
            double x = lifeStartX + i * lifeGap;
            double y = lifeStartY;

            lifeImage.draw(x, y);
        }
    }

    private void drawWave() {
        defaultFont.drawString(waveText + " 1", waveX, waveY);
    }
    private void drawScore() {
        defaultFont.drawString(scoreText + " " + score, scoreX, scoreY);
    }

    private void initEnemies() {
        int count = 0;
        while (gameProps.getProperty("enemy." + count + ".posX") != null) {
            count++;
        }
        enemyNumber = count;
        enemies = new Enemy[enemyNumber];

        // Getting enemies
        String enemy = gameProps.getProperty("enemy.image");
        for (int i = 0; i < enemyNumber; i++) {
            double x = Double.parseDouble(
                    gameProps.getProperty("enemy." + i + ".posX")
            );

            double speed = Double.parseDouble(
                    gameProps.getProperty("enemy." + i + ".movementSpeed")
            );

            int arrivalTime = Integer.parseInt(
                    gameProps.getProperty("enemy." + i + ".arrivalTime")
            );

            enemies[i] = new Enemy(x, speed, enemy, arrivalTime);
        }
    }

    // Used for resetting the game after pressing 'R' with every initial data
    private void resetGame() {
        score = 0;
        time = 0;
        timeScale = 1;
        screenState.screenBattle();
        isInvincible = false;

        player = new Player(
                screenWidth / 2.0,
                Integer.parseInt(gameProps.getProperty("player.posY")),
                Double.parseDouble(gameProps.getProperty("player.speed")),
                Integer.parseInt(gameProps.getProperty("player.initialLives")),
                gameProps.getProperty("player.image"),
                Double.parseDouble(gameProps.getProperty("projectile.movementSpeed")),
                gameProps.getProperty("projectile.image"),
                Integer.parseInt(gameProps.getProperty("player.shootCooldown"))
        );

        initEnemies();
    }

    public static void main(String[] args) {
        Properties gameProps = IOUtils.readPropertiesFile(System.getProperty("gameData"));
        ShadowAliens game = new ShadowAliens(gameProps);
        game.run();
    }

}