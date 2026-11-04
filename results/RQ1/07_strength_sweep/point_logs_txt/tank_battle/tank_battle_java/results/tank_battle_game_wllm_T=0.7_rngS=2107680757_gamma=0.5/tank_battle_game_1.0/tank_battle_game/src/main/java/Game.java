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
        // Mark game as running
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
     * Updates the game state including movement and collision detection.
     * This method handles the core game logic for each frame.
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
     * Handles movement of all bullets in the game.
     * Removes bullets that have moved outside the map boundaries.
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
                if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                    validBullets[validCount++] = bullet;
                }
            }
        }
        
        // Replace bullets array with valid bullets only
        bullets = new Bullet[validCount];
        System.arraycopy(validBullets, 0, bullets, 0, validCount);
    }
    
    /**
     * Detects collisions between game entities.
     * This method handles collision detection and response.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            if (tank != null) {
                collisionDetector.detectBoundaryCollision(tank, map.getBoundaries());
            }
        }
        collisionDetector.detectBoundaryCollision(player, map.getBoundaries());
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle visual rendering.
     */
    private void render() {
        // In a real implementation, this would render the game state
        // For now, we just print a simple message
        System.out.println("Rendering game state...");
    }
}