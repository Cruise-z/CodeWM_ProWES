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

    // Game state
    private boolean isRunning;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries,
     * collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[]{
            new Tank(500, 100),
            new Tank(500, 500),
            new Tank(100, 500)
        };
        this.bullets = new Bullet[0]; // Empty array initially
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Main game loop that controls the flow of the game.
     * Continuously updates game state until the game is stopped.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Update bullets
            updateBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore(this);
            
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
     * Updates the position of all bullets in the game.
     * Removes bullets that have gone off-screen or hit something.
     */
    private void updateBullets() {
        // Create a new array for bullets that are still active
        Bullet[] activeBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            // Move each bullet
            bullet.move();
            
            // Check if bullet is still within bounds
            if (isWithinBounds(bullet)) {
                // Add to active bullets array
                Bullet[] temp = new Bullet[activeBullets.length + 1];
                System.arraycopy(activeBullets, 0, temp, 0, activeBullets.length);
                temp[activeBullets.length] = bullet;
                activeBullets = temp;
            }
        }
        
        // Replace bullets array with active bullets
        bullets = activeBullets;
    }

    /**
     * Checks if a bullet is within the game boundaries.
     *
     * @param bullet The bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet's position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }

    // Getters for game entities (used by other classes)
    
    /**
     * Gets the player tank.
     *
     * @return Player tank object
     */
    public Tank getPlayer() {
        return player;
    }

    /**
     * Gets the array of enemy tanks.
     *
     * @return Array of enemy tank objects
     */
    public Tank[] getEnemies() {
        return enemies;
    }

    /**
     * Gets the array of bullets.
     *
     * @return Array of bullet objects
     */
    public Bullet[] getBullets() {
        return bullets;
    }

    /**
     * Adds a bullet to the game.
     *
     * @param bullet Bullet to add
     */
    public void addBullet(Bullet bullet) {
        Bullet[] temp = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, temp, 0, bullets.length);
        temp[bullets.length] = bullet;
        bullets = temp;
    }

    /**
     * Gets the map object.
     *
     * @return Map object
     */
    public Map getMap() {
        return map;
    }

    /**
     * Gets the collision detector.
     *
     * @return CollisionDetector object
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the score board.
     *
     * @return ScoreBoard object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}