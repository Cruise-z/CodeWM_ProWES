/**
 * Game class orchestrates the main game loop and manages game state.
 * This class coordinates all game entities and systems.
 */
public class Game {
    // Game entities and systems
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    /**
     * Default constructor initializes game components.
     */
    public Game() {
        // Initialize game components
        this.map = new Map();
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[]{new Tank(500, 500), new Tank(600, 600)};
        this.bullets = new Bullet[0]; // Empty array initially
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * checking collisions, and managing the score.
     */
    public void run() {
        // Game loop simulation
        // In a real implementation, this would run continuously until game over
        
        // Example of game flow:
        // 1. Update player position
        player.move();
        
        // 2. Player fires bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Add bullet to bullets array
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = playerBullet;
            bullets = newBullets;
        }
        
        // 3. Update enemy positions
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // 4. Move all bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // 5. Detect collisions
        collisionDetector.detectCollisions(this);
        
        // 6. Update score based on game events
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