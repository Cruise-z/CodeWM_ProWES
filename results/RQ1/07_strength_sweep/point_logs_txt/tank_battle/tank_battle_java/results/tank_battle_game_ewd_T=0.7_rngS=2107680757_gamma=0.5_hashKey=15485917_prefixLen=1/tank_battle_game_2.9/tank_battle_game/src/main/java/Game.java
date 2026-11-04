/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game lifecycle.
 */
public class Game {
    /** Player tank controlled by the user */
    private Tank player;
    
    /** Array of enemy tanks */
    private Tank[] enemies;
    
    /** Array of active bullets in the game */
    private Bullet[] bullets;
    
    /** Game map defining boundaries and constraints */
    private Map map;
    
    /** Collision detector for handling entity interactions */
    private CollisionDetector collisionDetector;
    
    /** Score board tracking game progress */
    private ScoreBoard scoreBoard;
    
    /** Default constructor initializes game components */
    public Game() {
        this.player = new Tank(100, 100);  // Initialize player at position (100, 100)
        this.enemies = new Tank[3];        // Initialize 3 enemy tanks
        this.bullets = new Bullet[0];      // Start with no bullets
        this.map = new Map();              // Initialize map with default boundaries
        this.collisionDetector = new CollisionDetector();  // Initialize collision detector
        this.scoreBoard = new ScoreBoard();  // Initialize score board
        
        // Initialize enemy tanks at different positions
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
    }
    
    /**
     * Main game loop that runs the simulation
     * Updates all game entities and handles game state transitions
     */
    public void run() {
        // Simulate game loop - in a real implementation this would run continuously
        // or be driven by a game engine's tick system
        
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
        for (int i = 0; i < bullets.length; i++) {
            bullets[i].move();
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score based on game events
        scoreBoard.updateScore();
    }
    
    // Getters for game components (used by collision detector and score board)
    public Tank getPlayer() {
        return player;
    }
    
    public Tank[] getEnemies() {
        return enemies;
    }
    
    public Bullet[] getBullets() {
        return bullets;
    }
    
    public Map getMap() {
        return map;
    }
    
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}