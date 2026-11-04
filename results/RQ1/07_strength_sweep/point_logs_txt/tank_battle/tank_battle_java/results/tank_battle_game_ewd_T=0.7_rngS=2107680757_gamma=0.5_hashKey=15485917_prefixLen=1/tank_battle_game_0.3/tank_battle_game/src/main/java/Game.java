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
     * Default constructor initializes the game components.
     * Sets up the player tank, enemy tanks, map, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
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
            
            // Render game (in a real implementation, this would handle drawing)
            render();
            
            // Control game speed
            try {
                Thread.sleep(100); // Sleep for 100ms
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
        
        // Move enemy tanks (simple AI - move towards player)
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
     * Moves all bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for updated bullets
        Bullet[] newBullets = new Bullet[0];
        
        // Iterate through existing bullets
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
        
        // Update bullets array
        bullets = newBullets;
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        int mapWidth = map.getBoundaries().width;
        int mapHeight = map.getBoundaries().height;
        
        // Check if bullet is within map boundaries
        return bullet.getX() >= 0 && bullet.getX() <= mapWidth &&
               bullet.getY() >= 0 && bullet.getY() <= mapHeight;
    }
    
    /**
     * Detects collisions between game entities.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player, scoreBoard);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            if (tank != null) {
                collisionDetector.checkTankBoundaryCollision(tank, map);
            }
        }
        collisionDetector.checkTankBoundaryCollision(player, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real implementation, this would render the game state
        // For now, we'll just print some debug info
        System.out.println("Rendering game state...");
        System.out.println("Player at: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Number of bullets: " + bullets.length);
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}