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
     * Default constructor initializes the game with default settings.
     * Sets up the player tank, enemy tanks, map, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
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
     * Continuously updates game state until the game is stopped.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would handle display)
            render();
            
            // Control game speed
            try {
                Thread.sleep(100); // 10 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by moving entities and checking for collisions.
     * This method represents the core game logic update cycle.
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
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score based on game events
        scoreBoard.updateScore();
    }
    
    /**
     * Moves all active bullets in the game.
     * Removes bullets that have gone out of bounds or hit something.
     */
    private void moveBullets() {
        // Create a new array for valid bullets
        Bullet[] validBullets = new Bullet[bullets.length];
        int validCount = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Move the bullet
                bullet.move();
                
                // Check if bullet is still within map boundaries
                if (isWithinBounds(bullet)) {
                    validBullets[validCount++] = bullet;
                }
            }
        }
        
        // Update bullets array with only valid bullets
        bullets = new Bullet[validCount];
        System.arraycopy(validBullets, 0, bullets, 0, validCount);
    }
    
    /**
     * Checks if a bullet is within the game map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet's position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    /**
     * Detects collisions between game entities.
     * Handles collisions between bullets, tanks, and map boundaries.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            if (tank != null) {
                collisionDetector.checkBoundaryCollision(tank, map);
            }
        }
        collisionDetector.checkBoundaryCollision(player, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle drawing graphics.
     */
    private void render() {
        // In a real implementation, this would handle rendering
        // For now, we just print a simple status message
        System.out.println("Game running... Player at (" + player.getX() + ", " + player.getY() + ")");
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}