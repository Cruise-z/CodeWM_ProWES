/**
 * Game class orchestrates the main game loop and manages game entities.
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

    // Game constants
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor for the Game class.
     * Initializes all game components including player tank, enemy tanks,
     * map boundaries, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // Player at position (100, 100) with 50 health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemy tanks
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200, 30); // Enemies positioned at (200+i*50, 200) with 30 health
        }
    }

    /**
     * Main game loop that runs the game.
     * Continuously updates game state until the game ends.
     */
    public void run() {
        // Game loop
        while (isGameRunning()) {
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
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the positions of all active bullets.
     * Removes bullets that have gone off-screen or hit something.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullet if it goes off screen or hits something
                if (!isBulletActive(bullets[i])) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Checks if a bullet is still active (on screen and hasn't hit anything).
     * 
     * @param bullet the bullet to check
     * @return true if the bullet is still active, false otherwise
     */
    private boolean isBulletActive(Bullet bullet) {
        // Simple check - bullet is active if it's within map boundaries
        return bullet != null && 
               bullet.getX() >= 0 && 
               bullet.getX() <= map.getBoundaries().width &&
               bullet.getY() >= 0 && 
               bullet.getY() <= map.getBoundaries().height;
    }

    /**
     * Determines if the game should continue running.
     * 
     * @return true if game is still running, false if game has ended
     */
    private boolean isGameRunning() {
        // Game continues if player tank is alive
        return player.getHealth() > 0;
    }
}