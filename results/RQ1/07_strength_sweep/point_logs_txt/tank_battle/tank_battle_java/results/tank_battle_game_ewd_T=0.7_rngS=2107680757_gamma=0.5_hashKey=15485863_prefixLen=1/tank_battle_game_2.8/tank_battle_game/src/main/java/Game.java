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
    
    // Game constants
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
            // Simple initialization - in a real game this would be more sophisticated
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }
    
    /**
     * Main game loop that runs the game simulation.
     */
    public void run() {
        // In a real implementation, this would be a continuous loop
        // For this exercise, we'll simulate a single frame
        
        // Move player tank
        player.move();
        
        // Move all bullets
        moveBullets();
        
        // Move enemies
        moveEnemies();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }
    
    /**
     * Moves all enemy tanks.
     */
    private void moveEnemies() {
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
    }
    
    /**
     * Detects collisions between game entities.
     */
    private void detectCollisions() {
        collisionDetector.detectCollisions(player, enemies, bullets, map);
    }
}