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
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * handling input, rendering (in a real implementation), and checking
     * for game over conditions.
     */
    public void run() {
        // Mark game as running
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Handle collisions
            handleCollisions();
            
            // Update score
            scoreBoard.updateScore();
            
            // Simple delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the positions of all game entities.
     * This method handles movement of tanks and bullets.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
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
        
        // Fire bullets (example logic)
        Bullet newBullet = player.fire();
        if (newBullet != null) {
            // Add new bullet to array
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = newBullet;
            bullets = newBullets;
        }
    }
    
    /**
     * Handles collisions between game entities.
     * Detects collisions and processes appropriate responses.
     */
    private void handleCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions with map boundaries
        collisionDetector.detectBoundaryCollisions(bullets, map);
    }
}