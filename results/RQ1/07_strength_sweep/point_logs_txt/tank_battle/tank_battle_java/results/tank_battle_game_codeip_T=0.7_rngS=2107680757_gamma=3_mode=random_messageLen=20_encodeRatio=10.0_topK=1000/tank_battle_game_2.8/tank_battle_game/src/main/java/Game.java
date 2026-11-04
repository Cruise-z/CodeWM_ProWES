/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game lifecycle.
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
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries,
     * collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default starting position
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies
        for (int i = 0; i < MAX_ENEMIES; i++) {
            enemies[i] = new Tank(200 + i * 50, 200);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Continuously updates game state until the game ends.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // with continuous updates and rendering
        
        // For now, we'll simulate a simple game flow
        updateGame();
        checkCollisions();
        updateScore();
    }

    /**
     * Updates the state of all game entities.
     * Moves tanks and bullets, handles firing actions.
     */
    private void updateGame() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Player fires bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Enemy tanks fire bullets (simplified)
        for (Tank enemy : enemies) {
            if (enemy != null) {
                Bullet enemyBullet = enemy.fire();
                if (enemyBullet != null) {
                    addBullet(enemyBullet);
                }
            }
        }
    }

    /**
     * Checks for collisions between game entities.
     * Uses the collision detector to identify any collisions.
     */
    private void checkCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between bullets and map boundaries
        collisionDetector.detectBoundaryCollisions(bullets, map);
    }

    /**
     * Updates the game score based on detected events.
     */
    private void updateScore() {
        // Update score based on collisions and game events
        scoreBoard.updateScore();
    }

    /**
     * Adds a bullet to the bullets array.
     * 
     * @param bullet the bullet to be added
     */
    private void addBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }
}