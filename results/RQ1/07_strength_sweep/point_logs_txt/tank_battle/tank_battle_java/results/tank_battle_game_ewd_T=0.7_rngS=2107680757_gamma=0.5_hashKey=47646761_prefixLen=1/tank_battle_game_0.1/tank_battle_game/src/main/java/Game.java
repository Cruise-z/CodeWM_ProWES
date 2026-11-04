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
     * Moves all bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for active bullets
        Bullet[] activeBullets = new Bullet[bullets.length];
        int activeCount = 0;
        
        // Move each bullet and filter out those that are no longer active
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
                
                // Check if bullet is still within map boundaries
                if (isWithinMap(bullet)) {
                    activeBullets[activeCount++] = bullet;
                }
            }
        }
        
        // Replace bullets array with active bullets only
        bullets = new Bullet[activeCount];
        System.arraycopy(activeBullets, 0, bullets, 0, activeCount);
    }
    
    /**
     * Checks if a bullet is within map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if bullet is within map boundaries, false otherwise
     */
    private boolean isWithinMap(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    /**
     * Detects collisions between game entities.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between player and enemies
        collisionDetector.detectCollisions(player, enemies);
        
        // Detect collisions between bullets and map boundaries
        collisionDetector.detectCollisions(bullets, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real implementation, this method would handle rendering
        // For now, we'll just print a simple status message
        System.out.println("Rendering game state...");
    }
}