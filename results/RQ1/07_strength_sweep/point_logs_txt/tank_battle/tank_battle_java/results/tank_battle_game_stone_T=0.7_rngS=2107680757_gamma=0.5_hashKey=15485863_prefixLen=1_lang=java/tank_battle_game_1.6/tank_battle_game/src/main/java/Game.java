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
            enemies[i] = new Tank(200 + i * 50, 200);
        }
        this.bullets = new Bullet[0];
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * handling user input, and rendering the game world.
     */
    public void run() {
        // Mark game as running
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (placeholder for actual rendering)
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
     * Updates the game state.
     * Handles movement of tanks and bullets, collision detection,
     * and score updates.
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
     * Moves all bullets in the game.
     * Removes bullets that have gone out of bounds or hit something.
     */
    private void moveBullets() {
        // Create a new array for active bullets
        Bullet[] activeBullets = new Bullet[bullets.length];
        int activeCount = 0;
        
        for (Bullet bullet : bullets) {
            // Move the bullet
            bullet.move();
            
            // Check if bullet is still active (within bounds)
            if (isWithinBounds(bullet)) {
                activeBullets[activeCount++] = bullet;
            }
        }
        
        // Update bullets array with only active bullets
        bullets = new Bullet[activeCount];
        System.arraycopy(activeBullets, 0, bullets, 0, activeCount);
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
     *
     * @param bullet the bullet to check
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        int mapWidth = map.getBoundaries().width;
        int mapHeight = map.getBoundaries().height;
        
        // Check if bullet is within map boundaries
        return bullet.getX() >= 0 && bullet.getX() <= mapWidth &&
               bullet.getY() >= 0 && bullet.getY() <= mapHeight;
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real game, this would handle rendering logic
        // For now, we just print a simple message
        System.out.println("Rendering game...");
    }
    
    // Getters for game entities (used by other classes)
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