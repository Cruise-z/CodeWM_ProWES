/**
 * Game class orchestrates the main game loop and manages game state.
 * This class coordinates all game entities and systems.
 */
public class Game {
    // Game entities and systems
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    /**
     * Default constructor initializes game components.
     */
    public Game() {
        // Initialize game components
        this.map = new Map();
        this.player = new Tank(100, 100); // Start position for player
        this.enemies = new Tank[3]; // Initialize 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Initially no bullets
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs the game.
     * This method controls the flow of the game by updating all game elements
     * and checking for collisions and score updates.
     */
    public void run() {
        // Game loop
        while (true) {
            // Update player tank
            player.move();

            // Update enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }

            // Handle player firing
            Bullet bullet = player.fire();
            if (bullet != null) {
                // Add bullet to array
                Bullet[] newBullets = new Bullet[bullets.length + 1];
                System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
                newBullets[bullets.length] = bullet;
                bullets = newBullets;
            }

            // Update all bullets
            for (int i = 0; i < bullets.length; i++) {
                bullets[i].move();
            }

            // Detect collisions
            collisionDetector.detectCollisions(this);

            // Update score
            scoreBoard.updateScore();
        }
    }

    // Getters for game entities (needed for testing and access)
    public Tank getPlayer() {
        return player;
    }

    public Tank[] getEnemies() {
        return enemies;
    }

    public Bullet[] getBullets() {
        return bullets;
    }

    public Map getMap() {
        return map;
    }

    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}