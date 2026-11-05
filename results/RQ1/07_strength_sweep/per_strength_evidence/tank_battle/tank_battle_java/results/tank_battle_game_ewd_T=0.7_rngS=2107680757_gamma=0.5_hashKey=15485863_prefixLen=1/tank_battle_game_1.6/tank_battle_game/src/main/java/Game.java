/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score tracking.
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
     * Default constructor initializes the game with default settings.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[]{new Tank(500, 500), new Tank(600, 600)};
        this.bullets = new Bullet[0]; // Empty array initially
        this.map = new Map();
        
        // Initialize game systems
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Runs the main game loop.
     * This method controls the flow of the game including:
     * - Updating game state
     * - Handling input
     * - Rendering (not implemented here)
     * - Checking collisions
     * - Updating scores
     */
    public void run() {
        // Mark game as running
        this.isRunning = true;
        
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
            scoreBoard.updateScore();
            
            // Small delay to control game speed (simulated)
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
     */
    private void updateBullets() {
        // Create a new array for updated bullets
        Bullet[] newBullets = new Bullet[bullets.length];
        int index = 0;
        
        // Move each bullet and collect those still in bounds
        for (Bullet bullet : bullets) {
            bullet.move();
            
            // Only keep bullets that are still within map boundaries
            if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                newBullets[index++] = bullet;
            }
        }
        
        // Trim the array to actual number of active bullets
        if (index < newBullets.length) {
            Bullet[] trimmedBullets = new Bullet[index];
            System.arraycopy(newBullets, 0, trimmedBullets, 0, index);
            this.bullets = trimmedBullets;
        } else {
            this.bullets = newBullets;
        }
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
     * Adds a bullet to the game.
     * 
     * @param bullet the bullet to add
     */
    public void addBullet(Bullet bullet) {
        // Create new array with one additional slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Update reference
        this.bullets = newBullets;
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        this.isRunning = false;
    }
}