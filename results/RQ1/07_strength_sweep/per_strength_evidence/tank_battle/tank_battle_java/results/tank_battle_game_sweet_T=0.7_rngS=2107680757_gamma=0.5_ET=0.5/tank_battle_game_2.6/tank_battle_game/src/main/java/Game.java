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
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 50, 200);
        }
        this.bullets = new Bullet[0]; // Empty array initially
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Runs the main game loop.
     * This method controls the flow of the game including updating game state,
     * handling input, detecting collisions, and rendering (simulated).
     */
    public void run() {
        // Mark game as running
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Update bullets
            updateBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore();
            
            // Simulate frame delay
            try {
                Thread.sleep(100); // 100ms delay per frame
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the positions of all bullets in the game.
     * Removes bullets that have gone off-screen or hit something.
     */
    private void updateBullets() {
        // Create a new array for valid bullets
        Bullet[] validBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            // Move the bullet
            bullet.move();
            
            // Check if bullet is still within bounds
            if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                // Add to valid bullets array
                Bullet[] temp = new Bullet[validBullets.length + 1];
                System.arraycopy(validBullets, 0, temp, 0, validBullets.length);
                temp[validBullets.length] = bullet;
                validBullets = temp;
            }
        }
        
        // Replace bullets array with valid ones
        bullets = validBullets;
    }
    
    // Getters and setters for game entities
    
    /**
     * Gets the player tank.
     * 
     * @return the player tank
     */
    public Tank getPlayer() {
        return player;
    }
    
    /**
     * Gets the enemy tanks.
     * 
     * @return array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets the bullets in the game.
     * 
     * @return array of bullets
     */
    public Bullet[] getBullets() {
        return bullets;
    }
    
    /**
     * Adds a bullet to the game.
     * 
     * @param bullet the bullet to add
     */
    public void addBullet(Bullet bullet) {
        Bullet[] temp = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, temp, 0, bullets.length);
        temp[bullets.length] = bullet;
        bullets = temp;
    }
    
    /**
     * Gets the game map.
     * 
     * @return the game map
     */
    public Map getMap() {
        return map;
    }
    
    /**
     * Gets the collision detector.
     * 
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the score board.
     * 
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
    
    /**
     * Sets the running state of the game.
     * 
     * @param running true to start the game, false to stop it
     */
    public void setRunning(boolean running) {
        isRunning = running;
    }
}