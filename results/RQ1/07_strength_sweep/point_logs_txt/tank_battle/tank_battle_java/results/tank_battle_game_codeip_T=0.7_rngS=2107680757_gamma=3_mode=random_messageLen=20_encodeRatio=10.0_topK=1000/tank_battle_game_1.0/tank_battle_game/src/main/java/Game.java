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
     * Sets up the player tank, enemy tanks, map boundaries, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize map with boundaries
        this.map = new Map();
        
        // Initialize game systems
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
            this.enemies[i] = new Tank(x, y, 30); // x, y, health
        }
    }

    /**
     * Main game loop that runs until the game ends.
     * Handles player input, updates game state, detects collisions, and updates score.
     */
    public void run() {
        // In a real implementation, this would contain a game loop with timing control
        // For simplicity, we'll simulate one iteration
        
        // Move player tank
        player.move();
        
        // Player fires bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move all enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Adds a bullet to the bullets array.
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

    /**
     * Moves all active bullets in the game.
     */
    private void moveAllBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }

    /**
     * Detects collisions between game entities and handles appropriate responses.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Check collisions between tanks and map boundaries
        for (Tank enemy : enemies) {
            if (enemy != null) {
                collisionDetector.checkBoundaryCollision(enemy, map.getBoundaries());
            }
        }
        
        collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
    }
}