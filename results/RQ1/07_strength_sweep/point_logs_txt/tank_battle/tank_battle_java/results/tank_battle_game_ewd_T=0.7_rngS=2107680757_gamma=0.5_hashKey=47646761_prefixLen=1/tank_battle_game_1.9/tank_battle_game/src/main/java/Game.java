/**
 * Game class orchestrates the main game loop and manages all game entities.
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
     * Constructor for the Game class.
     * Initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Default position for player tank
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
     * Main game loop.
     * Runs the game until it's stopped.
     */
    public void run() {
        isRunning = true;
        
        // In a real implementation, this would be a proper game loop
        // with timing control, input handling, rendering, etc.
        while (isRunning) {
            // Update game state
            update();
            
            // Check for collisions
            checkCollisions();
            
            // Update score
            scoreBoard.updateScore();
            
            // For demo purposes, we'll break after one iteration
            isRunning = false;
        }
    }
    
    /**
     * Updates the positions of all game entities.
     * Handles tank movement and bullet movement.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Move bullets
        for (Bullet bullet : bullets) {
            bullet.move();
        }
        
        // Fire bullets (for demonstration)
        Bullet newBullet = player.fire();
        if (newBullet != null) {
            // Add bullet to array (in a real implementation, this would be more sophisticated)
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = newBullet;
            bullets = newBullets;
        }
    }
    
    /**
     * Checks for collisions between game entities.
     * Uses the CollisionDetector to determine what has collided.
     */
    private void checkCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        collisionDetector.detectBoundaryCollisions(enemies, map);
        collisionDetector.detectBoundaryCollisions(new Tank[]{player}, map);
    }
}