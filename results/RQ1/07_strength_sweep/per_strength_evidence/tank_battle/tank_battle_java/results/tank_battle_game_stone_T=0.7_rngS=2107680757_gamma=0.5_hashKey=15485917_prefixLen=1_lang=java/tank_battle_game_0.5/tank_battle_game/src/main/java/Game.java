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
     * Main game loop that runs until the game is stopped.
     * Controls the flow of the game by updating entities and checking collisions.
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
        // Create a new array without expired bullets
        Bullet[] activeBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
                
                // Check if bullet is still active (on screen)
                if (isOnScreen(bullet)) {
                    // Add to active bullets
                    Bullet[] temp = new Bullet[activeBullets.length + 1];
                    System.arraycopy(activeBullets, 0, temp, 0, activeBullets.length);
                    temp[activeBullets.length] = bullet;
                    activeBullets = temp;
                }
            }
        }
        
        // Replace bullets array with active ones
        bullets = activeBullets;
    }
    
    /**
     * Checks if a bullet is currently on screen.
     * 
     * @param bullet the bullet to check
     * @return true if bullet is on screen, false otherwise
     */
    private boolean isOnScreen(Bullet bullet) {
        // Simple boundary check - assumes map has defined boundaries
        // In a real implementation, this would check against actual map boundaries
        return bullet.getX() >= 0 && bullet.getY() >= 0;
    }
    
    // Getters for game entities (used by other classes like CollisionDetector and ScoreBoard)
    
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
     * @return array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets the array of bullets.
     * 
     * @return array of bullets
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
        Bullet[] temp = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, temp, 0, bullets.length);
        temp[bullets.length] = bullet;
        bullets = temp;
    }
    
    /**
     * Gets the game map.
     * 
     * @return the game map
     */
    public Map getMap() {
        return map;
    }
    
    /**
     * Gets the collision detector.
     * 
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the score board.
     * 
     * @return the score board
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