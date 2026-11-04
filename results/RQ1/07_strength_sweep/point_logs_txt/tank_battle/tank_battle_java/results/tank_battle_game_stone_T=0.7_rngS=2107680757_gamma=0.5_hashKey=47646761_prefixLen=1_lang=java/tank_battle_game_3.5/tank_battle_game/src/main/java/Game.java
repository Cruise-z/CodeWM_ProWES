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
     * This method controls the flow of the game by updating positions,
     * checking collisions, and updating scores.
     */
    public void run() {
        // Simple game loop - in a real implementation this would be more complex
        // and might include timing mechanisms
        
        // Move player tank
        player.move();
        
        // Fire bullet from player tank
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move all enemy tanks
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Fire bullet from each enemy tank
        for (Tank enemy : enemies) {
            Bullet enemyBullet = enemy.fire();
            if (enemyBullet != null) {
                addBullet(enemyBullet);
            }
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Adds a bullet to the bullets array.
     * 
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        // Create new array with one additional slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Replace reference
        this.bullets = newBullets;
    }
    
    /**
     * Moves all bullets in the game.
     */
    private void moveAllBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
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
     * Gets the enemy tanks.
     * 
     * @return Array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets the bullets.
     * 
     * @return Array of bullets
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