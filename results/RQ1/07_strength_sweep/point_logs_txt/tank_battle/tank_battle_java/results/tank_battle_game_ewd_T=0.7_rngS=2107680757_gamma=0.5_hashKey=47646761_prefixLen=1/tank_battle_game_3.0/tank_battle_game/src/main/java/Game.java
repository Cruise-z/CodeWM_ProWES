/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class is responsible for initializing game components and controlling
 * the overall game flow.
 */
public class Game {
    
    /** The player's tank */
    private Tank player;
    
    /** Array of enemy tanks */
    private Tank[] enemies;
    
    /** Array of active bullets */
    private Bullet[] bullets;
    
    /** The game map */
    private Map map;
    
    /** Collision detector for handling collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking game score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game components
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize player tank
        this.player = new Tank(100, 100);
        
        // Initialize enemy tanks
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        
        // Initialize bullets array
        this.bullets = new Bullet[0];
    }
    
    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * checking for collisions, and updating scores.
     */
    public void run() {
        // In a real implementation, this would contain the game loop
        // For now, we'll demonstrate the basic structure
        
        // Move player tank
        player.move();
        
        // Fire bullet from player
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Add bullet to active bullets array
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
        
        // Update score
        scoreBoard.updateScore();
    }
}