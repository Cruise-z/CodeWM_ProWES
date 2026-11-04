/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle including initialization, updating game state,
 * detecting collisions, and managing the score.
 */
public class Game {
    // Game entities
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    // Constants for game configuration
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 50;

    /**
     * Constructor for Game class.
     * Initializes all game components including player tank, enemy tanks,
     * bullets array, map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemy tanks
        for (int i = 0; i < MAX_ENEMIES; i++) {
            enemies[i] = new Tank(200 + i * 100, 50, 30);
        }
    }

    /**
     * Main game loop method.
     * Runs the game until interrupted.
     */
    public void run() {
        try {
            // Game loop
            while (!Thread.currentThread().isInterrupted()) {
                update();
                Thread.sleep(100); // Sleep to control game speed
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Updates the game state.
     * Moves entities, detects collisions, and updates the score.
     */
    private void update() {
        // Move player tank
        player.move();

        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                enemy.move();
            }
        }

        // Move bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }

        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);

        // Update score
        scoreBoard.updateScore();
    }
}