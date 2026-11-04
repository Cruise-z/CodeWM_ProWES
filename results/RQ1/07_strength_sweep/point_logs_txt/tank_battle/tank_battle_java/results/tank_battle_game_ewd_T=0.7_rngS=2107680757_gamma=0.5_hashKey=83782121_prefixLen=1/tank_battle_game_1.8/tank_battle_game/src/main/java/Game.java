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
     * Constructor initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.map = new Map();
        this.player = new Tank(100, 100, 50); // Example initial position and health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies
        initializeEnemies();
    }

    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Generate random position within map boundaries
            int x = (int) (Math.random() * (map.getBoundaries().width - 50));
            int y = (int) (Math.random() * (map.getBoundaries().height - 50));
            enemies[i] = new Tank(x, y, 50); // Example health value
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Updates game state and handles user input.
     */
    public void run() {
        // Game loop continues until game ends
        while (!isGameOver()) {
            // Update player tank
            player.move();
            
            // Player can fire bullets
            if (shouldPlayerFire()) {
                Bullet bullet = player.fire();
                if (bullet != null) {
                    addBullet(bullet);
                }
            }

            // Update enemy tanks
            updateEnemies();

            // Update all bullets
            updateBullets();

            // Detect collisions
            collisionDetector.detectCollisions(this);

            // Update score
            scoreBoard.updateScore();

            // Add delay or wait for next frame
            try {
                Thread.sleep(100); // Simple frame rate control
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Determines whether the player should fire a bullet.
     * In a real implementation, this would check for user input.
     *
     * @return true if player should fire, false otherwise
     */
    private boolean shouldPlayerFire() {
        // Placeholder for input handling
        return Math.random() > 0.95; // Random firing for demo purposes
    }

    /**
     * Updates all enemy tanks.
     */
    private void updateEnemies() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                enemy.move();
            }
        }
    }

    /**
     * Updates all active bullets.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                // Remove bullet if it goes out of bounds
                if (!isWithinMapBounds(bullets[i])) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Adds a new bullet to the game.
     *
     * @param bullet The bullet to add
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
     * Checks if a bullet is within map boundaries.
     *
     * @param bullet The bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinMapBounds(Bullet bullet) {
        return bullet.getX() >= 0 && bullet.getX() <= map.getBoundaries().width &&
               bullet.getY() >= 0 && bullet.getY() <= map.getBoundaries().height;
    }

    /**
     * Determines if the game is over.
     *
     * @return true if game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player's health reaches zero
        return player.getHealth() <= 0;
    }

    // Getters for game entities (used by collision detector and score board)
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