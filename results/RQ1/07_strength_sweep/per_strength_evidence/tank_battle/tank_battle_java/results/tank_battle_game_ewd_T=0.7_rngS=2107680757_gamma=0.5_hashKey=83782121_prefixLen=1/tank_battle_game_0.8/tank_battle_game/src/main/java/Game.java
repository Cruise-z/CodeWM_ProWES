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
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Empty array initially
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Main game loop method.
     * Runs the game until it's explicitly stopped.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would handle graphics)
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
     * Updates the game state including entity positions and collision detection.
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
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for updated bullets
        Bullet[] updatedBullets = new Bullet[bullets.length];
        int index = 0;
        
        // Move each bullet and keep only those still in bounds
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
                
                // Check if bullet is still within map boundaries
                if (isWithinBounds(bullet)) {
                    updatedBullets[index++] = bullet;
                }
            }
        }
        
        // Trim the array to actual size
        Bullet[] trimmedBullets = new Bullet[index];
        System.arraycopy(updatedBullets, 0, trimmedBullets, 0, index);
        bullets = trimmedBullets;
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     *
     * @param bullet the bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    /**
     * Detects collisions between game entities and handles the appropriate responses.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player, scoreBoard);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics and display updates.
     */
    private void render() {
        // In a real game, this would render the visual elements
        // For now, we just print a simple status message
        System.out.println("Game rendering...");
    }
}