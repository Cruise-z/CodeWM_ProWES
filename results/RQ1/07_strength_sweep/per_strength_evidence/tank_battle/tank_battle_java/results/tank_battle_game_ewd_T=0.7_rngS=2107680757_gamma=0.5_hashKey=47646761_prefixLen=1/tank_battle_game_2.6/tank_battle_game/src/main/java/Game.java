/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement, firing, collision detection, and scoring.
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
    private boolean gameRunning;
    
    /**
     * Constructor for the Game class.
     * Initializes all game components and entities.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Default position for player
        this.enemies = new Tank[3];  // Create 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0];  // Start with no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.gameRunning = true;
    }
    
    /**
     * Main game loop.
     * Runs until the game is no longer running.
     */
    public void run() {
        while (gameRunning) {
            // Update game state
            update();
            
            // Process input (in a real implementation, this would come from user input)
            processInput();
            
            // Render game state (in a real implementation, this would draw to screen)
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
     * Updates the game state including entity positions and game logic.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move bullets
        moveBullets();
        
        // Handle collisions
        handleCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Processes input from the player.
     * In a real implementation, this would read from keyboard or other input devices.
     */
    private void processInput() {
        // Example input handling - in a real game this would be more complex
        // For now we'll just simulate some movement
        
        // Move player tank right
        player.setDirection(1, 0);
        
        // Fire bullet every few frames (simplified)
        if (Math.random() > 0.95) {
            Bullet bullet = player.fire();
            if (bullet != null) {
                addBullet(bullet);
            }
        }
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would draw to a graphics context.
     */
    private void render() {
        // In a real implementation, this would draw all entities to screen
        System.out.println("Rendering game state...");
        System.out.println("Player at: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Enemy count: " + enemies.length);
        System.out.println("Bullet count: " + bullets.length);
    }
    
    /**
     * Moves all bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
        
        // Remove bullets that are off-screen or have hit something
        removeInactiveBullets();
    }
    
    /**
     * Handles collisions between game entities.
     */
    private void handleCollisions() {
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Process collisions
        // In a real implementation, this would check for bullet-tank hits, etc.
    }
    
    /**
     * Adds a bullet to the game.
     *
     * @param bullet The bullet to add
     */
    public void addBullet(Bullet bullet) {
        // Create new array with one additional slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Replace old array
        bullets = newBullets;
    }
    
    /**
     * Removes inactive bullets (those that are off-screen or have hit something).
     */
    private void removeInactiveBullets() {
        int activeCount = 0;
        
        // Count active bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                activeCount++;
            }
        }
        
        // If all bullets are active, no need to resize
        if (activeCount == bullets.length) {
            return;
        }
        
        // Create new array with only active bullets
        Bullet[] newBullets = new Bullet[activeCount];
        int newIndex = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                newBullets[newIndex++] = bullet;
            }
        }
        
        bullets = newBullets;
    }
    
    // Getters for game entities (needed for testing and potential future use)
    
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
    
    /**
     * Sets the game running state.
     *
     * @param running True if the game should continue running, false otherwise
     */
    public void setGameRunning(boolean running) {
        this.gameRunning = running;
    }
}