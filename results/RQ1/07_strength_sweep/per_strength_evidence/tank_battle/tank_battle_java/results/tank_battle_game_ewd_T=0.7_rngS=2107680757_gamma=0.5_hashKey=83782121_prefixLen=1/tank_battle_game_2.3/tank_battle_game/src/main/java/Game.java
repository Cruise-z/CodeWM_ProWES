/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score tracking throughout the game lifecycle.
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
    private static final int MAX_BULLETS = 100;
    private static final int MAX_ENEMIES = 10;

    /**
     * Constructor initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.map = new Map();
        this.player = new Tank(100, 100); // Default player position
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemies with default positions
        for (int i = 0; i < MAX_ENEMIES; i++) {
            enemies[i] = new Tank(200 + i * 50, 200);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Executes the sequence of operations in each frame:
     * 1. Update player tank
     * 2. Update enemy tanks
     * 3. Update bullets
     * 4. Detect collisions
     * 5. Update score
     */
    public void run() {
        // Game loop - simplified for demonstration
        // In a real game, this would typically run until game over condition
        for (int i = 0; i < 10; i++) { // Simulate 10 game ticks
            // Move player tank
            player.move();
            
            // Move enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Fire bullets from player
            Bullet playerBullet = player.fire();
            if (playerBullet != null) {
                addBullet(playerBullet);
            }
            
            // Fire bullets from enemies
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    Bullet enemyBullet = enemy.fire();
                    if (enemyBullet != null) {
                        addBullet(enemyBullet);
                    }
                }
            }
            
            // Move all bullets
            moveAllBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore();
        }
    }

    /**
     * Adds a bullet to the bullets array if space is available.
     *
     * @param bullet The bullet to be added
     */
    private void addBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }

    /**
     * Moves all existing bullets in the game.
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
     * @return The player tank
     */
    public Tank getPlayer() {
        return player;
    }

    /**
     * Gets the array of enemy tanks.
     *
     * @return Array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }

    /**
     * Gets the array of bullets.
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
}