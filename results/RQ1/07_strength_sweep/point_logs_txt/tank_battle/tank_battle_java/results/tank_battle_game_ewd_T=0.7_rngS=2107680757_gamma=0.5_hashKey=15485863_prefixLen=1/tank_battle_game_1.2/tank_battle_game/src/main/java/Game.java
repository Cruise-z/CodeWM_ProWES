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
        this.player = new Tank(100, 100);
        this.enemies = new Tank[3];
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
     * Main game loop that controls the flow of the game.
     * This method runs until the game is stopped.
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would handle graphics)
            render();
            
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
     * Updates the game state including tank movements, bullet movements,
     * collision detection, and score updates.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Handles movement of all bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for updated bullets
        Bullet[] newBullets = new Bullet[bullets.length];
        int index = 0;
        
        // Move each bullet and collect those still in bounds
        for (Bullet bullet : bullets) {
            bullet.move();
            // Only keep bullets that are still within map boundaries
            if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                newBullets[index++] = bullet;
            }
        }
        
        // Trim the array to actual number of valid bullets
        Bullet[] trimmedBullets = new Bullet[index];
        System.arraycopy(newBullets, 0, trimmedBullets, 0, index);
        bullets = trimmedBullets;
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics and UI updates.
     */
    private void render() {
        // In a real implementation, this would draw the game elements
        // For now, we just print a simple status message
        System.out.println("Game running...");
    }
    
    // Getters for game entities (used by collision detector and other systems)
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
     * Adds a bullet to the game.
     * @param bullet The bullet to add
     */
    public void addBullet(Bullet bullet) {
        // Create a new array with one more slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        // Add the new bullet
        newBullets[bullets.length] = bullet;
        bullets = newBullets;
    }
    
    /**
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}