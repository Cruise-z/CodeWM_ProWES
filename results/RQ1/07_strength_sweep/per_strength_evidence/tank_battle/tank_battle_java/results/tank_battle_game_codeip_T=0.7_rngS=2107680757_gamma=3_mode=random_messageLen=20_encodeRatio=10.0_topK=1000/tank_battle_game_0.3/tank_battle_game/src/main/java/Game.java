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
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    // Game state
    private boolean isRunning;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries,
     * collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Start with no bullets
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Main game loop that runs until the game is stopped.
     * Controls the flow of the game by updating positions,
     * checking collisions, and managing scores.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Update bullets
            updateBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore();
            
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
     * Updates the position of all active bullets.
     * Removes bullets that have gone out of bounds or hit something.
     */
    private void updateBullets() {
        // Create a temporary array for valid bullets
        Bullet[] validBullets = new Bullet[bullets.length];
        int validCount = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Move the bullet
                bullet.move();
                
                // Check if bullet is still within map boundaries
                if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                    validBullets[validCount++] = bullet;
                }
            }
        }
        
        // Replace bullets array with valid bullets only
        bullets = new Bullet[validCount];
        System.arraycopy(validBullets, 0, bullets, 0, validCount);
    }

    // Getters for game entities (used by collision detector and other components)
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

    /**
     * Adds a bullet to the game world.
     * Called when a tank fires a bullet.
     *
     * @param bullet the bullet to add
     */
    public void addBullet(Bullet bullet) {
        // Create new array with one more slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Replace reference
        bullets = newBullets;
    }

    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}