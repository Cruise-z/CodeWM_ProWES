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
        this.player = new Tank(100, 100); // Starting position for player
        this.enemies = new Tank[3]; // Create 3 enemy tanks
        this.bullets = new Bullet[100]; // Pre-allocate bullet array
        
        // Initialize map with default boundaries
        this.map = new Map();
        
        // Initialize game systems
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
        
        // Setup enemy tanks at different positions
        setupEnemies();
    }
    
    /**
     * Sets up the initial positions of enemy tanks.
     */
    private void setupEnemies() {
        // Place enemies at predefined positions
        this.enemies[0] = new Tank(500, 100);
        this.enemies[1] = new Tank(500, 300);
        this.enemies[2] = new Tank(500, 500);
    }
    
    /**
     * Main game loop method.
     * Runs the game until isRunning flag is set to false.
     */
    public void run() {
        // Mark game as running
        this.isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would handle graphics)
            render();
            
            // Small delay to control game speed
            try {
                Thread.sleep(100); // 100ms delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including entity movements and collision checks.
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
     * Handles movement of all active bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that have moved off-screen or hit something
                if (!isWithinMapBounds(bullets[i]) || bullets[i].isHit()) {
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if bullet is within map bounds, false otherwise
     */
    private boolean isWithinMapBounds(Bullet bullet) {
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
        
        // Detect collisions between tanks and map boundaries
        collisionDetector.checkTankBoundaries(enemies, map);
        collisionDetector.checkTankBoundaries(new Tank[]{player}, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics and UI updates.
     */
    private void render() {
        // In a real implementation, this would:
        // - Draw the map
        // - Draw all tanks
        // - Draw all bullets
        // - Update the score display
        // For now, we just print a simple message
        System.out.println("Rendering game state...");
    }
}