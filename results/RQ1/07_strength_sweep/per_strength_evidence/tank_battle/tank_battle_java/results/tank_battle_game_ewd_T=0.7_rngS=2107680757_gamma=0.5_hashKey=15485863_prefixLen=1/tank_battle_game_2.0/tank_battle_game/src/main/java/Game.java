/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score tracking.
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
     */
    public Game() {
        // Initialize game components
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize player tank
        this.player = new Tank(100, 100, 10); // x, y, health
        
        // Initialize enemy tanks
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(500 + i * 100, 50, 10);
        }
        
        // Initialize bullets array
        this.bullets = new Bullet[100]; // Maximum 100 bullets at once
        
        // Set initial game state
        this.isRunning = true;
    }
    
    /**
     * Main game loop that runs until the game is stopped.
     */
    public void run() {
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation this would handle display)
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
     * Updates the game state including tank movements, bullet movements,
     * collision detection, and score updates.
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
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Update score based on collisions
        scoreBoard.updateScore();
    }
    
    /**
     * Handles movement of all active bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that have moved off screen or hit something
                if (shouldRemoveBullet(bullets[i])) {
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Determines if a bullet should be removed from the game.
     * 
     * @param bullet the bullet to check
     * @return true if the bullet should be removed, false otherwise
     */
    private boolean shouldRemoveBullet(Bullet bullet) {
        // Simple check - remove if bullet is out of bounds
        return bullet.getX() < 0 || bullet.getX() > 800 || 
               bullet.getY() < 0 || bullet.getY() > 600;
    }
    
    /**
     * Renders the current state of the game.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real implementation, this would:
        // - Clear the screen
        // - Draw the map
        // - Draw tanks
        // - Draw bullets
        // - Draw score board
        
        System.out.println("Rendering game state...");
    }
}