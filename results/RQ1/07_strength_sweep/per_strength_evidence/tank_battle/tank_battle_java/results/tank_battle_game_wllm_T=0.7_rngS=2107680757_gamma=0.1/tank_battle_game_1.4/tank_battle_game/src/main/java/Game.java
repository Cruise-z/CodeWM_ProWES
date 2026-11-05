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
     * handling input, checking collisions, and rendering (if applicable).
     */
    public void run() {
        // Mark game as running
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Handle collisions
            checkCollisions();
            
            // Update score
            scoreBoard.updateScore();
            
            // Brief pause to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the state of all active game entities.
     * This includes moving tanks and bullets, and managing their lifecycles.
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
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
        
        // Remove expired bullets
        removeExpiredBullets();
    }
    
    /**
     * Checks for collisions between game entities.
     * Uses the collision detector to identify and process collisions.
     */
    private void checkCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        collisionDetector.detectBoundaryCollisions(enemies, map);
        collisionDetector.detectBoundaryCollisions(new Tank[]{player}, map);
    }
    
    /**
     * Removes bullets that have expired or gone off-screen.
     * This helps manage memory and performance by cleaning up inactive bullets.
     */
    private void removeExpiredBullets() {
        // Simple implementation: remove bullets that are null or out of bounds
        // In a real implementation, you might track bullet lifetime or position
        Bullet[] newBullets = new Bullet[bullets.length];
        int newIndex = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                newBullets[newIndex++] = bullet;
            }
        }
        
        // Shrink array if needed
        if (newIndex < bullets.length) {
            bullets = new Bullet[newIndex];
            System.arraycopy(newBullets, 0, bullets, 0, newIndex);
        }
    }
}