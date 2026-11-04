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
     * Default constructor for the Game class.
     * Initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 50, 200);
        }
        this.bullets = new Bullet[0]; // Start with no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * handling input, checking collisions, and rendering updates.
     */
    public void run() {
        // Mark game as running
        isRunning = true;
        
        // Main game loop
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
     * Updates the position of all active bullets.
     * Removes bullets that have moved off-screen or hit something.
     */
    private void updateBullets() {
        // Create a new array for bullets after update
        Bullet[] newBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            // Move the bullet
            bullet.move();
            
            // Check if bullet is still within bounds
            if (isWithinBounds(bullet)) {
                // Add to new array if still valid
                Bullet[] temp = new Bullet[newBullets.length + 1];
                System.arraycopy(newBullets, 0, temp, 0, newBullets.length);
                temp[newBullets.length] = bullet;
                newBullets = temp;
            }
        }
        
        // Replace bullets array with updated one
        bullets = newBullets;
    }
    
    /**
     * Checks if a bullet is within the game map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet's position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    // Getters for game entities (used by other classes like CollisionDetector)
    
    /**
     * Gets the player tank.
     * 
     * @return The player tank object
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
     * Gets the array of active bullets.
     * 
     * @return Array of bullet objects
     */
    public Bullet[] getBullets() {
        return bullets;
    }
    
    /**
     * Adds a bullet to the game.
     * 
     * @param bullet The bullet to add
     */
    public void addBullet(Bullet bullet) {
        Bullet[] temp = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, temp, 0, bullets.length);
        temp[bullets.length] = bullet;
        bullets = temp;
    }
    
    /**
     * Sets the running state of the game.
     * 
     * @param running The desired running state
     */
    public void setRunning(boolean running) {
        isRunning = running;
    }
}