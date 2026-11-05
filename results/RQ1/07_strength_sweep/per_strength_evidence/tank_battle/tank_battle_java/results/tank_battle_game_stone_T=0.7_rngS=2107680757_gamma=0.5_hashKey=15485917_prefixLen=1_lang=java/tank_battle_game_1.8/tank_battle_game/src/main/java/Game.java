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
        this.player = new Tank(100, 100);  // Start position for player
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
        // Create a new array for active bullets
        Bullet[] activeBullets = new Bullet[0];
        
        // Iterate through existing bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Move the bullet
                bullet.move();
                
                // Check if bullet is still within bounds
                if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                    // Add to active bullets if still valid
                    Bullet[] temp = new Bullet[activeBullets.length + 1];
                    System.arraycopy(activeBullets, 0, temp, 0, activeBullets.length);
                    temp[activeBullets.length] = bullet;
                    activeBullets = temp;
                }
            }
        }
        
        // Replace bullets array with updated active bullets
        bullets = activeBullets;
    }
    
    // Getters for game entities (used by other classes like CollisionDetector and ScoreBoard)
    
    /**
     * Gets the player tank.
     * @return the player tank
     */
    public Tank getPlayer() {
        return player;
    }
    
    /**
     * Gets the array of enemy tanks.
     * @return the array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets the array of bullets.
     * @return the array of bullets
     */
    public Bullet[] getBullets() {
        return bullets;
    }
    
    /**
     * Gets the game map.
     * @return the game map
     */
    public Map getMap() {
        return map;
    }
    
    /**
     * Gets the collision detector.
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the score board.
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
    
    /**
     * Adds a bullet to the game.
     * @param bullet the bullet to add
     */
    public void addBullet(Bullet bullet) {
        Bullet[] temp = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, temp, 0, bullets.length);
        temp[bullets.length] = bullet;
        bullets = temp;
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}