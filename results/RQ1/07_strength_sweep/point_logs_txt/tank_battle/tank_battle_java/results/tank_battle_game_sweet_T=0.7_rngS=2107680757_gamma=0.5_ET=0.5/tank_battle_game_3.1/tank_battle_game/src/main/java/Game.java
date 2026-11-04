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
     * Constructor initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Default position for player
        this.enemies = new Tank[3];  // Create 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0];  // Initially no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Starts the main game loop.
     * This method controls the flow of the game including updating game state,
     * handling input, rendering (in a real implementation), and checking win/lose conditions.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (placeholder for actual rendering logic)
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
     * Updates the game state by moving entities and checking for collisions.
     * This method handles the core game mechanics such as tank movement,
     * bullet movement, and collision detection.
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
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Check for collisions
        checkCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Renders the current game state.
     * In a full implementation, this would handle drawing graphics to screen.
     */
    private void render() {
        // Placeholder for rendering logic
        // In a real implementation, this would draw tanks, bullets, map boundaries, etc.
    }
    
    /**
     * Checks for collisions between game entities.
     * This method detects when bullets hit tanks or when tanks hit map boundaries.
     */
    private void checkCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            if (tank != null) {
                collisionDetector.detectBoundaryCollision(tank, map);
            }
        }
        collisionDetector.detectBoundaryCollision(player, map);
    }
}