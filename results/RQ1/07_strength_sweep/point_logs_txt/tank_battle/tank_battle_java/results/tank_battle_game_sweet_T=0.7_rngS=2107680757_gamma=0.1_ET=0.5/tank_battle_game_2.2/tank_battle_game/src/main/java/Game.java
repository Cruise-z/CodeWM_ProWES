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

    // Game constants
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor initializes game components.
     * Sets up the player tank, enemy tanks, map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 10); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 50, 10);
        }
    }

    /**
     * Main game loop that runs the game.
     * Continuously updates game state and handles user input.
     */
    public void run() {
        // In a real implementation, this would contain the main game loop
        // with continuous updates, rendering, and input handling
        
        // For now, we'll simulate a simple game flow
        System.out.println("Starting game...");
        
        // Move player tank
        player.move();
        
        // Fire bullet from player
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
        
        System.out.println("Game round completed.");
    }

    /**
     * Adds a bullet to the game.
     * 
     * @param bullet the bullet to add
     */
    public void addBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }

    /**
     * Moves all active bullets in the game.
     */
    public void moveAllBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }

    // Getters for game entities (used by collision detector and other components)
    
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
     * Gets the array of bullets.
     * 
     * @return array of bullets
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
}