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
    
    // Game systems
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;
    
    // Game state
    private boolean isRunning;
    
    /**
     * Default constructor initializes the game components.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Starting position for player
        this.enemies = new Tank[3];  // Initialize 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0];  // Start with no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Main game loop that runs the game until it's stopped.
     * This method handles updating game state, checking collisions,
     * and managing the score.
     */
    public void run() {
        isRunning = true;
        
        // Simple game loop - in a real implementation this would have
        // proper timing control and more sophisticated game mechanics
        while (isRunning) {
            // Update player tank
            player.move();
            
            // Update enemy tanks (simple AI)
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Update bullets
            updateBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore(this);
            
            // Small delay to control game speed (in a real game this would be more sophisticated)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the positions of all bullets in the game.
     * Removes bullets that have gone off-screen or hit something.
     */
    private void updateBullets() {
        // Create a new array for valid bullets
        Bullet[] validBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Move the bullet
                bullet.move();
                
                // Check if bullet is still within bounds
                if (isWithinBounds(bullet)) {
                    // Add to valid bullets array
                    Bullet[] temp = new Bullet[validBullets.length + 1];
                    System.arraycopy(validBullets, 0, temp, 0, validBullets.length);
                    temp[validBullets.length] = bullet;
                    validBullets = temp;
                }
            }
        }
        
        // Replace the old bullets array with the updated one
        bullets = validBullets;
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
     *
     * @param bullet The bullet to check
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        int minX = map.getBoundaries().x;
        int minY = map.getBoundaries().y;
        int maxX = minX + map.getBoundaries().width;
        int maxY = minY + map.getBoundaries().height;
        
        // Check if bullet position is within boundaries
        return bullet.getX() >= minX && bullet.getX() <= maxX &&
               bullet.getY() >= minY && bullet.getY() <= maxY;
    }
    
    // Getters for game entities (used by other components)
    
    /**
     * Gets the player tank.
     *
     * @return the player tank
     */
    public Tank getPlayer() {
        return player;
    }
    
    /**
     * Gets the array of enemy tanks.
     *
     * @return the array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets the array of bullets.
     *
     * @return the array of bullets
     */
    public Bullet[] getBullets() {
        return bullets;
    }
    
    /**
     * Adds a bullet to the game.
     *
     * @param bullet the bullet to add
     */
    public void addBullet(Bullet bullet) {
        // Create a new array with one additional slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        newBullets[bullets.length] = bullet;
        bullets = newBullets;
    }
    
    /**
     * Sets whether the game is running.
     *
     * @param running true to start the game, false to stop it
     */
    public void setRunning(boolean running) {
        isRunning = running;
    }
}