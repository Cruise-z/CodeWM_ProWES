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
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.map = new Map();
        this.player = new Tank(100, 100); // Start player at position (100, 100)
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies
        initializeEnemies();
    }

    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Generate random position for each enemy tank
            int x = (int)(Math.random() * 500) + 100;
            int y = (int)(Math.random() * 500) + 100;
            enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Updates game state and handles user input.
     */
    public void run() {
        // Game loop continues until interrupted
        while (!Thread.currentThread().isInterrupted()) {
            try {
                // Update player tank
                player.move();
                
                // Player can fire bullets
                if (Math.random() > 0.95) { // 5% chance per frame to fire
                    Bullet bullet = player.fire();
                    if (bullet != null) {
                        addBullet(bullet);
                    }
                }
                
                // Update all enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        enemy.move();
                        
                        // Enemies have a chance to fire
                        if (Math.random() > 0.98) { // 2% chance per frame to fire
                            Bullet bullet = enemy.fire();
                            if (bullet != null) {
                                addBullet(bullet);
                            }
                        }
                    }
                }
                
                // Update all bullets
                updateBullets();
                
                // Detect collisions
                collisionDetector.detectCollisions(this);
                
                // Update score based on game events
                scoreBoard.updateScore();
                
                // Small delay to control game speed
                Thread.sleep(100);
            } catch (InterruptedException e) {
                // Restore interrupt status and exit
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Adds a bullet to the active bullets array.
     *
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }

    /**
     * Updates all active bullets in the game.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Move the bullet
                bullets[i].move();
                
                // Remove bullet if it goes out of bounds or hits something
                if (isOutOfBounds(bullets[i]) || isHit(bullets[i])) {
                    bullets[i] = null; // Mark as inactive
                }
            }
        }
    }

    /**
     * Checks if a bullet has gone out of bounds.
     *
     * @param bullet The bullet to check
     * @return true if the bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is outside boundaries
        return !boundaries.contains(bullet.getX(), bullet.getY());
    }

    /**
     * Checks if a bullet has hit anything (simplified collision logic).
     *
     * @param bullet The bullet to check
     * @return true if the bullet has hit something, false otherwise
     */
    private boolean isHit(Bullet bullet) {
        // Simplified hit detection - in real game would check against tanks
        return false;
    }

    // Getter methods for testing and access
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