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
     * Constructor initializes all game components.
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
     * Main game loop that runs the game until it's stopped.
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
     * Updates all game elements including positions, collisions, and scores.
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
        // Create a new array for bullets after moving
        Bullet[] newBullets = new Bullet[bullets.length];
        int index = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Move bullet
                bullet.move();
                
                // Check if bullet is still within bounds
                if (isWithinBounds(bullet)) {
                    newBullets[index++] = bullet;
                }
            }
        }
        
        // Trim array to actual size
        Bullet[] trimmedBullets = new Bullet[index];
        System.arraycopy(newBullets, 0, trimmedBullets, 0, index);
        bullets = trimmedBullets;
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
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
        collisionDetector.detectCollisions(bullets, enemies, player, scoreBoard);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real game, this would render graphics
        // For now, we just print some debug info
        System.out.println("Rendering game state...");
        System.out.println("Player at: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Number of bullets: " + bullets.length);
    }
    
    /**
     * Fires a bullet from the player tank.
     */
    public void fireBullet() {
        Bullet newBullet = player.fire();
        if (newBullet != null) {
            // Add bullet to array
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = newBullet;
            bullets = newBullets;
        }
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}