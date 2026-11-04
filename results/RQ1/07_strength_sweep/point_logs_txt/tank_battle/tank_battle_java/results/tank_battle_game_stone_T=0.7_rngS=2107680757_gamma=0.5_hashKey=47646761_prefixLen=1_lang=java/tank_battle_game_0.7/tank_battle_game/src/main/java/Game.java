/**
 * Game class orchestrates the main game loop and manages all game entities.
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

    // Constants for game configuration
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Starting position for player
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize map with boundaries
        this.map = new Map();
        
        // Initialize game systems
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemy tanks
        initializeEnemies();
    }

    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Simple positioning - in a real game this would be more sophisticated
            int x = 200 + i * 100;
            int y = 200 + i * 50;
            this.enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Executes game updates and rendering in sequence.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // with input handling, update logic, and rendering
        
        // For now, we'll simulate a simple game flow
        simulateGameFlow();
    }

    /**
     * Simulates basic game flow for demonstration purposes.
     * In a real implementation, this would contain actual game mechanics.
     */
    private void simulateGameFlow() {
        // Move player tank
        player.move();
        
        // Player fires bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Update score
        scoreBoard.updateScore();
        
        // Move enemy tanks (simple AI)
        moveEnemies();
    }

    /**
     * Moves all active bullets in the game.
     */
    private void moveAllBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }

    /**
     * Moves all enemy tanks.
     */
    private void moveEnemies() {
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
    }

    /**
     * Adds a bullet to the game's bullet array.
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
}