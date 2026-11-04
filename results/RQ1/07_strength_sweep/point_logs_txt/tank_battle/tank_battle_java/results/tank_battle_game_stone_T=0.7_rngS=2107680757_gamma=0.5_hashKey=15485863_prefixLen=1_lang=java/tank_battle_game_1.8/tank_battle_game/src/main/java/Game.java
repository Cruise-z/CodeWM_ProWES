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
        this.player = new Tank(100, 100);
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
     * Runs the main game loop.
     * Continuously updates game state until the game is stopped.
     */
    public void run() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Handle collisions
            handleCollisions();
            
            // Update score
            scoreBoard.updateScore();
            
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
     * Updates the positions of all game entities.
     * Moves tanks and bullets, handles player input.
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
        
        // Handle player firing
        handlePlayerFiring();
    }
    
    /**
     * Handles collision detection and response.
     * Checks for collisions between bullets, tanks, and map boundaries.
     */
    private void handleCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        collisionDetector.detectBoundaryCollisions(enemies, map);
        collisionDetector.detectBoundaryCollisions(new Tank[]{player}, map);
    }
    
    /**
     * Moves all active bullets forward.
     */
    private void moveBullets() {
        // Create a new array for updated bullets
        Bullet[] newBullets = new Bullet[0];
        
        // Iterate through existing bullets
        for (Bullet bullet : bullets) {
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
        
        // Replace old bullet array with updated one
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
     * Handles player firing actions.
     * Creates a new bullet when player fires.
     */
    private void handlePlayerFiring() {
        // Simulate player firing (in a real implementation, this would be triggered by input)
        Bullet newBullet = player.fire();
        
        // If bullet was fired, add to bullet array
        if (newBullet != null) {
            Bullet[] temp = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, temp, 0, bullets.length);
            temp[bullets.length] = newBullet;
            bullets = temp;
        }
    }
}