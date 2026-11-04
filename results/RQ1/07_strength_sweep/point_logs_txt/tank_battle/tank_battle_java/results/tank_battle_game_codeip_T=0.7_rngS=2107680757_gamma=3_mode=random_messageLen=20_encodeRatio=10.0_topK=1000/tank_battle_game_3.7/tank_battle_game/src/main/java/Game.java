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
     * Constructor for Game class.
     * Initializes all game components including player tank, enemy tanks,
     * map boundaries, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(400, 300); // Center position
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemy tanks at random positions
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Simple initialization - in a real game these would be placed
            // at strategic locations or randomized
            this.enemies[i] = new Tank(100 + i * 100, 100);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Runs continuously until the game ends.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // with timing controls, input handling, rendering, etc.
        
        // For this exercise, we'll simulate a basic game flow
        
        // Move player tank
        player.move();
        
        // Player fires bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Add bullet to bullet array (simplified)
            addBullet(playerBullet);
        }
        
        // Move all enemy tanks (simplified)
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Update score based on collisions
        scoreBoard.updateScore(collisionDetector.getCollisions());
        
        // Print current score (for demonstration purposes)
        System.out.println("Current Score: " + scoreBoard.getScore());
    }

    /**
     * Adds a bullet to the bullets array.
     * In a more robust implementation, this would handle bullet management
     * with proper indexing or dynamic arrays.
     *
     * @param bullet the bullet to be added
     */
    private void addBullet(Bullet bullet) {
        // Find first available slot in bullets array
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }

    /**
     * Moves all active bullets in the game.
     * This method iterates through the bullets array and calls move() on each.
     */
    private void moveAllBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }
}