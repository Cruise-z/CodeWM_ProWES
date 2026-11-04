/**
 * Game class orchestrates the game lifecycle and manages all game entities.
 * This class coordinates the movement, firing, collision detection, and scoring.
 */
public class Game {
    /** The player's tank */
    private Tank player;
    
    /** Array of enemy tanks */
    private Tank[] enemies;
    
    /** Array of bullets currently in play */
    private Bullet[] bullets;
    
    /** The game map with boundaries */
    private Map map;
    
    /** Collision detector for detecting collisions between entities */
    private CollisionDetector collisionDetector;
    
    /** Score board to track game score */
    private ScoreBoard scoreBoard;
    
    /** Default constructor initializes game components */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[]{new Tank(500, 500), new Tank(600, 600)};
        this.bullets = new Bullet[0];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Runs the main game loop.
     * Continuously updates game state, detects collisions, and updates scores.
     */
    public void run() {
        // Simulate game loop
        for (int i = 0; i < 10; i++) {
            // Move player tank
            player.move();
            
            // Move enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Fire bullets (simplified logic for demo)
            if (i % 3 == 0) {
                Bullet bullet = player.fire();
                if (bullet != null) {
                    // Add bullet to active bullets array
                    Bullet[] newBullets = new Bullet[bullets.length + 1];
                    System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
                    newBullets[bullets.length] = bullet;
                    bullets = newBullets;
                }
            }
            
            // Move all bullets
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    bullet.move();
                }
            }
            
            // Detect collisions
            collisionDetector.detectCollisions(player, enemies, bullets, map);
            
            // Update score based on collisions
            scoreBoard.updateScore();
        }
    }
}