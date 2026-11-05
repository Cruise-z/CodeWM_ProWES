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

    /**
     * Default constructor for the Game class.
     * Initializes all game components including player, enemies, map, etc.
     */
    public Game() {
        // Initialize game components
        this.player = new Tank(100, 100);
        this.enemies = new Tank[]{new Tank(500, 500), new Tank(600, 600)};
        this.bullets = new Bullet[0]; // Start with no bullets
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Runs the main game loop.
     * This method controls the flow of the game by calling the appropriate methods
     * in the correct order for each frame.
     */
    public void run() {
        // In a real game, this would contain a loop with fixed time steps
        // For simplicity, we'll just perform one iteration here
        
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Fire bullets (simplified logic)
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Expand bullets array with new bullet
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = playerBullet;
            bullets = newBullets;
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