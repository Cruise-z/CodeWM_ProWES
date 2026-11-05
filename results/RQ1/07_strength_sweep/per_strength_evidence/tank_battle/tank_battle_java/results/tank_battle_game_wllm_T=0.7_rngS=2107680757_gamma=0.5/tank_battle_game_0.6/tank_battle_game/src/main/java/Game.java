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
     * Updates the game state including entity movements and collision checks.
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
     * Handles movement of all bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for active bullets
        Bullet[] activeBullets = new Bullet[bullets.length];
        int activeCount = 0;
        
        // Move each bullet and filter out those that have gone off-screen or hit something
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
                
                // Check if bullet is still within bounds
                if (isWithinBounds(bullet)) {
                    activeBullets[activeCount++] = bullet;
                }
            }
        }
        
        // Update bullets array with only active bullets
        bullets = new Bullet[activeCount];
        System.arraycopy(activeBullets, 0, bullets, 0, activeCount);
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
        
        // Check if bullet position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    /**
     * Detects collisions between game entities.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            if (tank != null) {
                collisionDetector.detectBoundaryCollision(tank, map);
            }
        }
        collisionDetector.detectBoundaryCollision(player, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real implementation, this would handle drawing the game state
        // For now, we'll just print some debug information
        System.out.println("Rendering game state...");
        System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Number of bullets: " + bullets.length);
        System.out.println("Enemies alive: " + countAliveEnemies());
    }
    
    /**
     * Counts the number of alive enemies.
     * 
     * @return number of alive enemies
     */
    private int countAliveEnemies() {
        int count = 0;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                count++;
            }
        }
        return count;
    }
}