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
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map, collision detector, and scoreboard.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 10); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 50, 10);
        }
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs until the game ends.
     * Controls the flow of the game by updating entities and checking for collisions.
     */
    public void run() {
        // Simple game loop - in a real implementation this would have timing control
        while (true) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Update bullets
            for (int i = 0; i < bullets.length; i++) {
                if (bullets[i] != null) {
                    bullets[i].move();
                }
            }
            
            // Handle player firing
            Bullet playerBullet = player.fire();
            if (playerBullet != null) {
                addBullet(playerBullet);
            }
            
            // Handle enemy firing (simplified)
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    Bullet enemyBullet = enemy.fire();
                    if (enemyBullet != null) {
                        addBullet(enemyBullet);
                    }
                }
            }
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score board
            scoreBoard.updateScore();
            
            // In a real game, we would add delay or frame limiting here
            try {
                Thread.sleep(100); // Small delay to control game speed
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Adds a bullet to the bullets array.
     * Finds the first available slot to place the bullet.
     *
     * @param bullet the bullet to add
     */
    private void addBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }

    // Getters for game entities (used by collision detector and other components)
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