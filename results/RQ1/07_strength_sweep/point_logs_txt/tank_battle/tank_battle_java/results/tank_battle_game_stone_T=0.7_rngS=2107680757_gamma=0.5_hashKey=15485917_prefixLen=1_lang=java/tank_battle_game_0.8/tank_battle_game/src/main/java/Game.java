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
     * Default constructor initializes the game components.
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
     * Main game loop that runs until the game is stopped.
     * This method handles updating game state, checking collisions,
     * and managing the score.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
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
     * Updates the positions of all bullets in the game.
     * Removes bullets that have gone off-screen or hit something.
     */
    private void updateBullets() {
        // Create a temporary array to hold active bullets
        Bullet[] activeBullets = new Bullet[bullets.length];
        int activeCount = 0;
        
        // Update each bullet and collect active ones
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
                // Check if bullet is still within bounds
                if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                    activeBullets[activeCount++] = bullet;
                }
            }
        }
        
        // Replace bullets array with active bullets only
        bullets = new Bullet[activeCount];
        System.arraycopy(activeBullets, 0, bullets, 0, activeCount);
    }
    
    // Getters for game entities (used by other classes like CollisionDetector and ScoreBoard)
    
    /**
     * Gets the player tank.
     *
     * @return the player tank
     */
    public Tank getPlayer() {
        return player;
    }
    
    /**
     * Gets the array of enemy tanks.
     *
     * @return the array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets the array of bullets.
     *
     * @return the array of bullets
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
        // Create a new array with one more slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        // Add new bullet
        newBullets[bullets.length] = bullet;
        // Replace reference
        bullets = newBullets;
    }
    
    /**
     * Checks if the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}