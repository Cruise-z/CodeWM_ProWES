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
     * Default constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3]; // Initialize array for enemies
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Start with empty bullet array
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Main game loop.
     * Runs the game until isRunning flag is set to false.
     */
    public void run() {
        // Set game to running state
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would handle drawing)
            render();
            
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
     * Updates the game state.
     * Handles player input, moves entities, detects collisions, and updates score.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks (simple AI - move towards player)
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score based on game events
        scoreBoard.updateScore();
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real implementation, this would draw the game elements
        // For now, we just print a simple message
        System.out.println("Rendering game state...");
    }
    
    // Getters for game entities (used by collision detector and other systems)
    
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
        // Create a new array with increased size
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Update reference
        bullets = newBullets;
    }
    
    /**
     * Removes a bullet from the game.
     *
     * @param bullet the bullet to remove
     */
    public void removeBullet(Bullet bullet) {
        // Find bullet index and create new array without it
        int index = -1;
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                index = i;
                break;
            }
        }
        
        if (index != -1) {
            Bullet[] newBullets = new Bullet[bullets.length - 1];
            
            // Copy elements before the index
            System.arraycopy(bullets, 0, newBullets, 0, index);
            
            // Copy elements after the index
            System.arraycopy(bullets, index + 1, newBullets, index, 
                           bullets.length - index - 1);
            
            // Update reference
            bullets = newBullets;
        }
    }
    
    /**
     * Sets the running state of the game.
     *
     * @param running the new running state
     */
    public void setRunning(boolean running) {
        isRunning = running;
    }
}