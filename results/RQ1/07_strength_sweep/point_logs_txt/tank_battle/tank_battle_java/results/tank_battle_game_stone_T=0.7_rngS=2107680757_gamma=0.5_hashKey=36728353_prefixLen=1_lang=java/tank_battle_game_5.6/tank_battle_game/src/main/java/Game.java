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
     * Run the main game loop.
     * This method controls the game flow by calling the appropriate methods
     * in the correct order for each frame.
     */
    public void run() {
        // Simulate a simple game loop
        // In a real implementation, this would run continuously until game over
        player.move();
        player.fire();
        
        // Move all bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Update score
        scoreBoard.updateScore();
    }
}