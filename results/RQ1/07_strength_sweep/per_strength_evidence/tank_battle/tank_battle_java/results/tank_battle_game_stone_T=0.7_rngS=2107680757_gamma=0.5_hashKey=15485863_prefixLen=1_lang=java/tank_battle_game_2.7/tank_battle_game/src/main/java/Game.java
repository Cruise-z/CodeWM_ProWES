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
    private boolean gameRunning;
    
    /**
     * Default constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Start with empty bullet array
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.gameRunning = true;
    }
    
    /**
     * Main game loop.
     * Continuously updates game state until game ends.
     */
    public void run() {
        // Game loop continues while game is running
        while (gameRunning) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Handle player firing
            Bullet playerBullet = player.fire();
            if (playerBullet != null) {
                addBullet(playerBullet);
            }
            
            // Handle enemy firing (simplified for this implementation)
            for (Tank enemy : enemies) {
                Bullet enemyBullet = enemy.fire();
                if (enemyBullet != null) {
                    addBullet(enemyBullet);
                }
            }
            
            // Update all bullets
            updateBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score based on game events
            scoreBoard.updateScore();
            
            // Simple frame delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Adds a bullet to the game's bullet array.
     * 
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        // Create new array with one additional slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Replace reference
        this.bullets = newBullets;
    }
    
    /**
     * Updates position of all bullets in the game.
     */
    private void updateBullets() {
        // Create new array to hold active bullets
        Bullet[] activeBullets = new Bullet[0];
        
        // Process each bullet
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Move the bullet
                bullet.move();
                
                // Check if bullet is still within map boundaries
                if (isWithinBoundaries(bullet)) {
                    // Add to active bullets if still valid
                    Bullet[] temp = new Bullet[activeBullets.length + 1];
                    System.arraycopy(activeBullets, 0, temp, 0, activeBullets.length);
                    temp[activeBullets.length] = bullet;
                    activeBullets = temp;
                }
            }
        }
        
        // Update bullets array with only active bullets
        this.bullets = activeBullets;
    }
    
    /**
     * Checks if a bullet is within map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if bullet is within boundaries, false otherwise
     */
    private boolean isWithinBoundaries(Bullet bullet) {
        // Get map boundaries
        int mapWidth = map.getBoundaries().width;
        int mapHeight = map.getBoundaries().height;
        
        // Get bullet position
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is within map bounds
        return bulletX >= 0 && bulletX <= mapWidth && bulletY >= 0 && bulletY <= mapHeight;
    }
}