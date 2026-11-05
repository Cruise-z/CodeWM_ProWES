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

    /**
     * Default constructor for the Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position for player tank
        this.enemies = new Tank[3]; // Initialize 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Initially empty bullet array
        this.map = new Map(); // Initialize map with default boundaries
        this.collisionDetector = new CollisionDetector(); // Initialize collision detector
        this.scoreBoard = new ScoreBoard(); // Initialize score board
    }

    /**
     * Runs the main game loop.
     * This method controls the game flow by updating positions,
     * checking collisions, and managing scores.
     */
    public void run() {
        // Game loop simulation
        for (int i = 0; i < 10; i++) { // Simulate 10 game steps
            // Move player tank
            player.move();

            // Move enemies
            for (Tank enemy : enemies) {
                enemy.move();
            }

            // Player fires bullet
            Bullet playerBullet = player.fire();
            if (playerBullet != null) {
                // Add bullet to bullets array
                Bullet[] newBullets = new Bullet[bullets.length + 1];
                System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
                newBullets[bullets.length] = playerBullet;
                bullets = newBullets;
            }

            // Move all bullets
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    bullet.move();
                }
            }

            // Detect collisions
            collisionDetector.detectCollisions(this);

            // Update score
            scoreBoard.updateScore();
        }
    }

    // Getters for game entities (used for testing purposes)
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