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
        this.enemies = new Tank[3];  // Initialize array for enemy tanks
        this.bullets = new Bullet[100];  // Initialize array for bullets
        
        // Create enemy tanks at different positions
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        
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
     * handling input, processing collisions, and rendering (in a real implementation).
     */
    public void run() {
        // Mark the game as running
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update game entities
            update();
            
            // Process collisions
            processCollisions();
            
            // Update score board
            scoreBoard.updateScore();
            
            // Simulate frame delay (in a real implementation, this would be replaced
            // with actual game timing mechanisms)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the state of all game entities.
     * Moves tanks and bullets, handles player input, etc.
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
        
        // Handle player firing
        Bullet bullet = player.fire();
        if (bullet != null) {
            addBullet(bullet);
        }
        
        // Handle enemy firing (simplified)
        for (Tank enemy : enemies) {
            if (enemy != null) {
                Bullet enemyBullet = enemy.fire();
                if (enemyBullet != null) {
                    addBullet(enemyBullet);
                }
            }
        }
    }
    
    /**
     * Processes all collisions between game entities.
     * Checks for collisions between bullets, tanks, and map boundaries.
     */
    private void processCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        collisionDetector.detectBoundaryCollisions(enemies, map);
        collisionDetector.detectBoundaryCollisions(new Tank[]{player}, map);
    }
    
    /**
     * Adds a bullet to the bullets array.
     * 
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }
}