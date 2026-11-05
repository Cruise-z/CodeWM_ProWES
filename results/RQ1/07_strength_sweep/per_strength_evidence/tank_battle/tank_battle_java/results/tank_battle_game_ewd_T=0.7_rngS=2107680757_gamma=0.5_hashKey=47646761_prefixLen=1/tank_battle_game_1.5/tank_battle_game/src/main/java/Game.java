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
        this.player = new Tank(100, 100);
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Start with empty bullet array
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Main game loop that controls the flow of the game.
     * Runs until the game is explicitly stopped.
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
     * Updates all game entities and checks for collisions.
     * This method handles the core game logic including movement,
     * shooting, and collision detection.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemies
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Move bullets
        moveBullets();
        
        // Handle player firing
        handlePlayerFiring();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score based on collisions
        scoreBoard.updateScore(this);
    }
    
    /**
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for updated bullets
        Bullet[] newBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            // Move the bullet
            bullet.move();
            
            // Check if bullet is still within bounds
            if (isWithinBounds(bullet)) {
                // Add to new array if still valid
                Bullet[] temp = new Bullet[newBullets.length + 1];
                System.arraycopy(newBullets, 0, temp, 0, newBullets.length);
                temp[newBullets.length] = bullet;
                newBullets = temp;
            }
        }
        
        // Replace old bullet array with updated one
        bullets = newBullets;
    }
    
    /**
     * Checks if a bullet is within the game map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        int mapWidth = map.getBoundaries().width;
        int mapHeight = map.getBoundaries().height;
        
        // Check if bullet position is within map
        return bullet.getX() >= 0 && bullet.getX() <= mapWidth &&
               bullet.getY() >= 0 && bullet.getY() <= mapHeight;
    }
    
    /**
     * Handles player firing logic.
     * In a more complex implementation, this could involve input handling.
     */
    private void handlePlayerFiring() {
        // Player fires a bullet
        Bullet newBullet = player.fire();
        if (newBullet != null) {
            // Add bullet to game
            Bullet[] temp = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, temp, 0, bullets.length);
            temp[bullets.length] = newBullet;
            bullets = temp;
        }
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle visual output.
     */
    private void render() {
        // In a real implementation, this would render the game state
        // For now, we just print a simple status
        System.out.println("Game running...");
    }
    
    // Getters for game entities (used by collision detector and score board)
    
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
     * @return array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets the array of active bullets.
     * 
     * @return array of active bullets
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
     * Stops the game loop.
     */
    public void stop() {
        isRunning = false;
    }
}