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
            
            // Render game (in a real implementation, this would handle drawing)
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
            enemy.move();
        }
        
        // Move bullets
        moveBullets();
        
        // Check collisions
        checkCollisions();
        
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
                bullet.move();
                
                // Only keep bullets that are still within bounds
                if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                    newBullets[index++] = bullet;
                }
            }
        }
        
        // Shrink array to actual size
        Bullet[] finalBullets = new Bullet[index];
        System.arraycopy(newBullets, 0, finalBullets, 0, index);
        bullets = finalBullets;
    }
    
    /**
     * Checks for collisions between game entities.
     */
    private void checkCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            collisionDetector.checkBoundaryCollision(tank, map.getBoundaries());
        }
        
        collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle the visual output.
     */
    private void render() {
        // In a real implementation, this would handle rendering logic
        // For now, we just print a simple message
        System.out.println("Rendering game state...");
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}