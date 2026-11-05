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
     * Updates the game state by moving entities and checking for collisions.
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
        
        // Check for collisions
        checkCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for updated bullets
        Bullet[] newBullets = new Bullet[0];
        
        // Process each bullet
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Move the bullet
                bullet.move();
                
                // Check if bullet is still within bounds
                if (isWithinBounds(bullet)) {
                    // Add to new array if still valid
                    Bullet[] temp = new Bullet[newBullets.length + 1];
                    System.arraycopy(newBullets, 0, temp, 0, newBullets.length);
                    temp[newBullets.length] = bullet;
                    newBullets = temp;
                }
            }
        }
        
        // Replace bullets array with updated version
        bullets = newBullets;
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
        
        // Check if bullet position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    /**
     * Checks for collisions between game entities.
     */
    private void checkCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        collisionDetector.detectBoundaryCollisions(enemies, map);
        collisionDetector.detectBoundaryCollisions(new Tank[]{player}, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real implementation, this would handle rendering
        // For now, we'll just print a simple message
        System.out.println("Rendering game state...");
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}