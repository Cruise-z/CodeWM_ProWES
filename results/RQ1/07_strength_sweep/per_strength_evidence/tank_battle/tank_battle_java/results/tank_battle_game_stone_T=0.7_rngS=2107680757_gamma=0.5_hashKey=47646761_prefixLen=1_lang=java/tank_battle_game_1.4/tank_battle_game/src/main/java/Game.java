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
        this.player = new Tank(100, 100);  // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 50, 200);
        }
        this.bullets = new Bullet[0];  // Start with no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Main game loop that controls the flow of the game.
     * This method runs until the game is explicitly stopped.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would handle graphics)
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
     * Updates all game entities and handles game logic.
     * This includes moving tanks, bullets, checking collisions, and updating scores.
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
        
        // Check for collisions
        checkCollisions();
        
        // Update score board
        scoreBoard.updateScore();
    }
    
    /**
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for bullets after movement
        Bullet[] newBullets = new Bullet[bullets.length];
        int index = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
                
                // Only keep bullets that are still within bounds
                if (isWithinBounds(bullet)) {
                    newBullets[index++] = bullet;
                }
            }
        }
        
        // Trim the array to actual size
        Bullet[] trimmedBullets = new Bullet[index];
        System.arraycopy(newBullets, 0, trimmedBullets, 0, index);
        bullets = trimmedBullets;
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
     * In a real implementation, this would handle graphics and UI updates.
     */
    private void render() {
        // In a real implementation, this would:
        // - Draw the map
        // - Draw all tanks
        // - Draw all bullets
        // - Update the score display
        // - Handle user input for player tank
        
        // For now, we just print a simple status message
        System.out.println("Game running... Player at: (" + player.getX() + ", " + player.getY() + ")");
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}