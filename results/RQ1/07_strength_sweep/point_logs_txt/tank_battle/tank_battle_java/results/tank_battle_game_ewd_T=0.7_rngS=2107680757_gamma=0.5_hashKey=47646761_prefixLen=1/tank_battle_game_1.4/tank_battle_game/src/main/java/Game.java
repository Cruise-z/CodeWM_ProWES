/**
 * Game class orchestrates the main game loop and manages all game entities.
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
     * Constructor initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Default position for player tank
        this.enemies = new Tank[3];  // Create 3 enemy tanks
        this.bullets = new Bullet[100];  // Pre-allocate bullet array
        
        // Initialize map with default boundaries
        this.map = new Map();
        
        // Initialize game systems
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
        
        // Initialize enemy tanks at different positions
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
    }
    
    /**
     * Main game loop that controls the flow of the game.
     * Runs until the game is explicitly stopped.
     */
    public void run() {
        isRunning = true;
        
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would handle graphics)
            render();
            
            // Control game speed
            try {
                Thread.sleep(100);  // Sleep for 100ms between frames
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates all game entities and handles game logic.
     * This method is called every frame in the game loop.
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
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle drawing operations.
     */
    private void render() {
        // In a real implementation, this would render the game to screen
        // For now, we just print some debug info
        System.out.println("Rendering game state...");
    }
    
    // Getters for game entities (needed for collision detection and other systems)
    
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
     * Sets whether the game is running.
     *
     * @param running true if the game should continue running, false otherwise
     */
    public void setRunning(boolean running) {
        isRunning = running;
    }
}