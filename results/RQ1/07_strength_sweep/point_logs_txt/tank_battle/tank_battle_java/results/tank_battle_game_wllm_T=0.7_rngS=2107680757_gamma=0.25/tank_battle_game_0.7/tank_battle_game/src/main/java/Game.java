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
     * Main game loop method.
     * Runs the game until isRunning is set to false.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would handle display)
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
     * Updates the game state including entity movements and collision detection.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks (simple AI)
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
     * Handles bullet movement and cleanup of off-screen bullets.
     */
    private void moveBullets() {
        // Create a new array for valid bullets
        Bullet[] validBullets = new Bullet[bullets.length];
        int validCount = 0;
        
        // Move each bullet and check if it's still on screen
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
                
                // Check if bullet is still within map boundaries
                if (isWithinBounds(bullet)) {
                    validBullets[validCount++] = bullet;
                }
            }
        }
        
        // Replace bullets array with valid bullets only
        bullets = new Bullet[validCount];
        System.arraycopy(validBullets, 0, bullets, 0, validCount);
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     *
     * @param bullet the bullet to check
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player, scoreBoard);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            if (tank != null) {
                collisionDetector.checkBoundaryCollision(tank, map);
            }
        }
        
        // Detect collision between player tank and map boundaries
        collisionDetector.checkBoundaryCollision(player, map);
    }
    
    /**
     * Renders the current game state (placeholder for actual rendering logic).
     */
    private void render() {
        // In a real implementation, this would handle drawing the game state
        // For now, we just print some debug info
        System.out.println("Rendering game state...");
    }
}