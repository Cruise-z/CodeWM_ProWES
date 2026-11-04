/**
 * Game class orchestrates the main game loop and manages game state.
 * This class coordinates all game entities and systems.
 */
public class Game {
    // Game entities and systems
    private final Tank player;
    private final Tank[] enemies;
    private Bullet[] bullets;
    private final Map map;
    private final CollisionDetector collisionDetector;
    private final ScoreBoard scoreBoard;

    /**
     * Default constructor for the Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Player starts at position (100, 100)
        this.enemies = new Tank[]{
            new Tank(500, 500),
            new Tank(300, 200)
        };
        this.bullets = new Bullet[0]; // Initially no bullets
        this.map = new Map(); // Default map
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * checking for collisions, and updating scores.
     */
    public void run() {
        // Game loop - simplified for demonstration
        // In a real implementation, this would run continuously until game ends
        
        // Example of game flow:
        // 1. Move player tank
        player.move();
        
        // 2. Move enemy tanks
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // 3. Fire bullets (example)
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Add bullet to active bullets array
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = playerBullet;
            bullets = newBullets;
        }
        
        // 4. Move all bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // 5. Detect collisions
        collisionDetector.detectCollisions(this);
        
        // 6. Update score
        scoreBoard.updateScore();
    }

    // Getters for game components (for testing and potential future use)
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