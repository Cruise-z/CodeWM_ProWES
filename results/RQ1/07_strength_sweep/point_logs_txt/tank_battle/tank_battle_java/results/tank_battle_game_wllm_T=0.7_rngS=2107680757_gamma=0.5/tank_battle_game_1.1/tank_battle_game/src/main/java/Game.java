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
            enemy.move();
        }
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Handles the movement of all bullets in the game.
     * Removes bullets that have moved off-screen or hit something.
     */
    private void moveBullets() {
        // Create a new array for active bullets
        Bullet[] activeBullets = new Bullet[0];
        
        // Process existing bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Move the bullet
                bullet.move();
                
                // Check if bullet is still within bounds
                if (isWithinBounds(bullet)) {
                    // Add to active bullets
                    Bullet[] temp = new Bullet[activeBullets.length + 1];
                    System.arraycopy(activeBullets, 0, temp, 0, activeBullets.length);
                    temp[activeBullets.length] = bullet;
                    activeBullets = temp;
                }
            }
        }
        
        // Update bullets reference
        bullets = activeBullets;
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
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
     * Handles collisions between bullets and tanks.
     */
    private void detectCollisions() {
        // Get all collisions
        boolean[][] collisions = collisionDetector.detectCollisions(player, enemies, bullets);
        
        // Process collisions
        for (int i = 0; i < collisions.length; i++) {
            for (int j = 0; j < collisions[i].length; j++) {
                if (collisions[i][j]) {
                    // Handle collision (simplified)
                    if (i == 0) { // Player hit
                        player.takeDamage();
                    } else { // Enemy hit
                        enemies[i-1].takeDamage();
                    }
                }
            }
        }
    }
    
    /**
     * Renders the current game state.
     * In a full implementation, this would handle drawing operations.
     */
    private void render() {
        // In a real implementation, this would handle rendering logic
        // For now, we just print a simple message
        System.out.println("Rendering game...");
    }
}