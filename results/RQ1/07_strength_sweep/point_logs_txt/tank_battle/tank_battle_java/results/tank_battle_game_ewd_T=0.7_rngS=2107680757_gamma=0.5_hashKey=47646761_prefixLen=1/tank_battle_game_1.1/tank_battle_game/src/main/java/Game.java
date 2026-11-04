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
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3]; // Create 3 enemy tanks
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
     * Main game loop that controls the flow of the game.
     * Runs until the game is explicitly stopped.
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
                Thread.sleep(100); // Sleep for 100ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates all game entities and handles game logic.
     * This method is called every frame in the game loop.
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
     * @param bullet the bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        int mapWidth = map.getBoundaries().width;
        int mapHeight = map.getBoundaries().height;
        
        // Check if bullet position is within map
        return (bullet.getX() >= 0 && bullet.getX() <= mapWidth &&
                bullet.getY() >= 0 && bullet.getY() <= mapHeight);
    }
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            if (tank != null) {
                collisionDetector.checkBoundaryCollision(tank, map);
            }
        }
        
        collisionDetector.checkBoundaryCollision(player, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics and UI updates.
     */
    private void render() {
        // In a real implementation, this would draw the game state
        // For now, we'll just print some debug information
        System.out.println("Rendering game state...");
        System.out.println("Player at: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Enemies: " + enemies.length);
        System.out.println("Bullets: " + bullets.length);
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}