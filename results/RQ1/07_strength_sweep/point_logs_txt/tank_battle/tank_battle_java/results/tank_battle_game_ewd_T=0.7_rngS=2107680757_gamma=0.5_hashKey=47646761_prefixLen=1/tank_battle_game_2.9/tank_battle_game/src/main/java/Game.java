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
    
    /** Game map containing boundaries */
    private Map map;
    
    /** Collision detector for handling collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** Maximum number of enemies */
    private static final int MAX_ENEMIES = 3;
    
    /** Maximum number of bullets */
    private static final int MAX_BULLETS = 50;
    
    /**
     * Constructor for Game class.
     * Initializes all game components including player tank, enemies,
     * map, collision detector, and score board.
     */
    public Game() {
        // Initialize game components
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemy tanks
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Place enemies at different positions
            int x = 500 + i * 100;
            int y = 50 + i * 50;
            this.enemies[i] = new Tank(x, y);
        }
    }
    
    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * checking for collisions, and updating scores.
     */
    public void run() {
        // Simple game loop - in a real implementation this would be more complex
        // and include proper timing mechanisms
        
        // Move player tank
        player.move();
        
        // Fire bullets from player
        Bullet bullet = player.fire();
        if (bullet != null) {
            addBullet(bullet);
        }
        
        // Move all bullets
        moveBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score board
        scoreBoard.updateScore();
    }
    
    /**
     * Adds a bullet to the array of active bullets.
     * 
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }
    
    /**
     * Moves all active bullets.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }
    
    // Getters for game components (needed for collision detection and other operations)
    
    /**
     * Gets the player tank.
     * 
     * @return The player tank
     */
    public Tank getPlayer() {
        return player;
    }
    
    /**
     * Gets the array of enemy tanks.
     * 
     * @return Array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets the array of active bullets.
     * 
     * @return Array of active bullets
     */
    public Bullet[] getBullets() {
        return bullets;
    }
    
    /**
     * Gets the game map.
     * 
     * @return The game map
     */
    public Map getMap() {
        return map;
    }
    
    /**
     * Gets the collision detector.
     * 
     * @return The collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the score board.
     * 
     * @return The score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}