/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game lifecycle.
 */
public class Game {
    // Game entities
    private final Tank player;
    private final Tank[] enemies;
    private Bullet[] bullets;
    private final Map map;
    private final CollisionDetector collisionDetector;
    private final ScoreBoard scoreBoard;

    /**
     * Default constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Player starts at position (100, 100)
        this.enemies = new Tank[]{
            new Tank(500, 500),
            new Tank(600, 600)
        };
        this.bullets = new Bullet[0]; // Start with no bullets
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs the simulation.
     * Continuously updates game state until the game ends.
     */
    public void run() {
        // In a real implementation, this would contain a loop with timing control
        // For now, we'll simulate a single frame of gameplay
        
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Fire bullets (simplified logic)
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            bullets = addBullet(bullets, playerBullet);
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Adds a new bullet to the array of active bullets.
     *
     * @param existingBullets Array of existing bullets
     * @param newBullet       New bullet to add
     * @return Updated array of bullets including the new one
     */
    private Bullet[] addBullet(Bullet[] existingBullets, Bullet newBullet) {
        Bullet[] newBullets = new Bullet[existingBullets.length + 1];
        System.arraycopy(existingBullets, 0, newBullets, 0, existingBullets.length);
        newBullets[existingBullets.length] = newBullet;
        return newBullets;
    }
    
    /**
     * Moves all active bullets in the game.
     */
    private void moveAllBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }
    
    // Getters for game entities (used by collision detector and other components)
    
    /**
     * Gets the player tank.
     *
     * @return Player tank object
     */
    public Tank getPlayer() {
        return player;
    }
    
    /**
     * Gets all enemy tanks.
     *
     * @return Array of enemy tank objects
     */
    public Tank[] getEnemies() {
        return enemies;
    }
    
    /**
     * Gets all active bullets.
     *
     * @return Array of bullet objects
     */
    public Bullet[] getBullets() {
        return bullets;
    }
    
    /**
     * Gets the game map.
     *
     * @return Map object representing game boundaries
     */
    public Map getMap() {
        return map;
    }
    
    /**
     * Gets the collision detector.
     *
     * @return CollisionDetector object
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the score board.
     *
     * @return ScoreBoard object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}