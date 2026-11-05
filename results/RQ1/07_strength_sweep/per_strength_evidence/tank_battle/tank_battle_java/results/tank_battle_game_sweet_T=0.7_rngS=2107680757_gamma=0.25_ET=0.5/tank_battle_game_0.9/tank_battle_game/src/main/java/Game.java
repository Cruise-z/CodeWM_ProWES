/**
 * Game class orchestrates the game lifecycle and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game loop.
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
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemy tanks
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Updates all game entities and handles game state transitions.
     */
    public void run() {
        // Game loop
        while (true) {
            // Move player tank
            player.move();
            
            // Move enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Move bullets
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    bullet.move();
                }
            }
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore();
            
            // Add some delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    // Getters for game entities (used by other classes like CollisionDetector)
    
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
     * Removes a bullet from the game.
     *
     * @param bullet the bullet to remove
     */
    public void removeBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}