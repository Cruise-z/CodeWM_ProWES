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
     * Sets up the player tank, enemy tanks, map, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Player starts at position (100, 100)
        this.enemies = new Tank[3];  // Create 3 enemy tanks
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
            
            // Handle player firing
            Bullet playerBullet = player.fire();
            if (playerBullet != null) {
                // Add bullet to array
                Bullet[] newBullets = new Bullet[bullets.length + 1];
                System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
                newBullets[bullets.length] = playerBullet;
                bullets = newBullets;
            }
            
            // Update all bullets
            for (int i = 0; i < bullets.length; i++) {
                bullets[i].move();
            }
            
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
     * Getter method for player tank.
     * 
     * @return the player tank object
     */
    public Tank getPlayer() {
        return player;
    }
    
    /**
     * Getter method for enemy tanks.
     * 
     * @return array of enemy tank objects
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Getter method for bullets.
     * 
     * @return array of bullet objects
     */
    public Bullet[] getBullets() {
        return bullets;
    }
    
    /**
     * Getter method for game map.
     * 
     * @return the game map object
     */
    public Map getMap() {
        return map;
    }
    
    /**
     * Getter method for collision detector.
     * 
     * @return the collision detector object
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Getter method for score board.
     * 
     * @return the score board object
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