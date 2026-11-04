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
    
    // Constants
    private static final int MAX_BULLETS = 100;
    private static final int MAX_ENEMIES = 10;
    
    /**
     * Constructor initializes game components.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize map
        this.map = new Map();
        
        // Initialize game systems
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemies
        initializeEnemies();
    }
    
    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Simple placement strategy - in real game this would be more sophisticated
            int x = 200 + i * 50;
            int y = 200 + (i % 3) * 50;
            enemies[i] = new Tank(x, y);
        }
    }
    
    /**
     * Main game loop that runs the game simulation.
     */
    public void run() {
        // Game loop
        while (true) {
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
     * Updates the game state including movement and collision detection.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks (simple AI - move towards player)
        moveEnemies();
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Moves all enemy tanks towards the player.
     */
    private void moveEnemies() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                enemy.move();
            }
        }
    }
    
    /**
     * Moves all active bullets.
     */
    private void moveBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }
    
    /**
     * Detects collisions between game entities.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Check collisions between tanks and map boundaries
        collisionDetector.detectBoundaryCollisions(enemies, map);
        collisionDetector.detectBoundaryCollisions(new Tank[]{player}, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics and UI updates.
     */
    private void render() {
        // In a real implementation, this would:
        // - Draw tanks
        // - Draw bullets
        // - Draw map boundaries
        // - Update score display
        // - Update health bars
        
        // For now, just print basic info
        System.out.println("Player Health: " + player.getHealth());
        System.out.println("Score: " + scoreBoard.getScore());
    }
}