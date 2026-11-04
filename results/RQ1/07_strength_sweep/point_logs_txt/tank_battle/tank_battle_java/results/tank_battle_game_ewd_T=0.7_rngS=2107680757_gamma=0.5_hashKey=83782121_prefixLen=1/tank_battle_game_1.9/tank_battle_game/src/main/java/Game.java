/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score tracking throughout the game lifecycle.
 */
public class Game {
    // Game entities
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    // Game constants
    private static final int MAX_BULLETS = 100;
    private static final int MAX_ENEMIES = 10;

    /**
     * Constructor initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.map = new Map();
        this.player = new Tank(100, 100); // Default player position
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemies with default positions
        for (int i = 0; i < MAX_ENEMIES; i++) {
            enemies[i] = new Tank(200 + i * 50, 200);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * This method continuously updates game state until the game ends.
     */
    public void run() {
        // Game loop
        while (true) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Update bullets
            updateBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(player, enemies, bullets, map);
            
            // Update score
            scoreBoard.updateScore();
            
            // Check game end conditions
            if (isGameOver()) {
                break;
            }
            
            // Small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the state of all active bullets in the game.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that go off-screen or hit something
                if (shouldRemoveBullet(bullets[i])) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Determines whether a bullet should be removed from the game.
     *
     * @param bullet The bullet to check
     * @return true if the bullet should be removed, false otherwise
     */
    private boolean shouldRemoveBullet(Bullet bullet) {
        // Simple check: remove if bullet is out of bounds
        return !map.getBoundaries().contains(bullet.getX(), bullet.getY());
    }

    /**
     * Checks if the game has ended.
     *
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player is destroyed or all enemies are destroyed
        return player.getHealth() <= 0 || areAllEnemiesDestroyed();
    }

    /**
     * Checks if all enemy tanks have been destroyed.
     *
     * @return true if all enemies are destroyed, false otherwise
     */
    private boolean areAllEnemiesDestroyed() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                return false;
            }
        }
        return true;
    }
}