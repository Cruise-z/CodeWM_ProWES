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
        Bullet[] newBullets = new Bullet[bullets.length];
        int bulletIndex = 0;
        
        for (Bullet bullet : bullets) {
            bullet.move();
            
            // Only keep bullets that are still within map boundaries
            if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                newBullets[bulletIndex++] = bullet;
            }
        }
        
        // Trim array to actual number of active bullets
        Bullet[] trimmedBullets = new Bullet[bulletIndex];
        System.arraycopy(newBullets, 0, trimmedBullets, 0, bulletIndex);
        bullets = trimmedBullets;
        
        // Handle player firing
        Bullet newBullet = player.fire();
        if (newBullet != null) {
            Bullet[] tempBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, tempBullets, 0, bullets.length);
            tempBullets[bullets.length] = newBullet;
            bullets = tempBullets;
        }
    }
    
    /**
     * Handles collision detection and response.
     * Checks for collisions between bullets, tanks, and map boundaries.
     */
    private void handleCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            collisionDetector.checkBoundaryCollision(tank, map.getBoundaries());
        }
        
        collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
    }
}