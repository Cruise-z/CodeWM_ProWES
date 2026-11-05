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
     * Default constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Player tank at position (100, 100)
        this.enemies = new Tank[]{new Tank(500, 500), new Tank(300, 200)};  // Enemy tanks
        this.bullets = new Bullet[0];  // Initially no bullets
        this.map = new Map();  // Default map boundaries
        this.collisionDetector = new CollisionDetector();  // Collision detection logic
        this.scoreBoard = new ScoreBoard();  // Score tracking
    }

    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating positions,
     * checking collisions, and managing scores.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate basic functionality
        
        // Move player tank
        player.move();
        
        // Fire a bullet from player tank
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Add bullet to array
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
        
        // Update score based on collisions
        scoreBoard.updateScore(this);
    }

    // Getters for game entities (needed for collision detection and score updates)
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