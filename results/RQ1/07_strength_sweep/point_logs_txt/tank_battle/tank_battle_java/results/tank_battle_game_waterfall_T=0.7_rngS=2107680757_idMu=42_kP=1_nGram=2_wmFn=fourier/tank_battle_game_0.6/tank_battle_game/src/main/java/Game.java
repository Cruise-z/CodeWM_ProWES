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
     * Default constructor for Game class.
     * Initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3]; // Initialize 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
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
     * Controls the flow of the game by updating game state and rendering.
     */
    public void run() {
        // Mark game as running
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game entities
            update();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore(this);
            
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
     * Updates the state of all game entities.
     * Moves tanks and bullets, handles firing actions.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Move bullets
        for (Bullet bullet : bullets) {
            bullet.move();
        }
        
        // Handle player firing
        if (Math.random() < 0.02) { // 2% chance per frame to fire
            Bullet newBullet = player.fire();
            if (newBullet != null) {
                addBullet(newBullet);
            }
        }
        
        // Handle enemy firing
        for (Tank enemy : enemies) {
            if (Math.random() < 0.01) { // 1% chance per frame to fire
                Bullet newBullet = enemy.fire();
                if (newBullet != null) {
                    addBullet(newBullet);
                }
            }
        }
    }
    
    /**
     * Adds a new bullet to the game.
     * 
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        // Create new array with increased size
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Update reference
        bullets = newBullets;
    }
    
    // Getters for game entities (used by other classes)
    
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
     * Gets the bullets in the game.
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