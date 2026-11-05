/**
 * Game class orchestrates the main game loop and manages game state.
 * This class coordinates all game entities and logic.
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
        // Initialize game components
        this.player = new Tank(100, 100);
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Start with no bullets
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Runs the main game loop.
     * This method controls the flow of the game including updating positions,
     * checking collisions, and managing the score.
     */
    public void run() {
        // Game loop - simplified for this example
        // In a real implementation, this would be a continuous loop
        // with proper timing and input handling
        
        // Move player tank
        player.move();
        
        // Player fires a bullet
        Bullet bullet = player.fire();
        if (bullet != null) {
            // Add bullet to array (simplified approach)
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = bullet;
            bullets = newBullets;
        }
        
        // Move all bullets
        for (Bullet b : bullets) {
            if (b != null) {
                b.move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }

    // Getters for game components (needed for testing and access)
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