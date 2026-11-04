/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game.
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
     * Constructor for the Game class.
     * Initializes all game components including player tank, enemy tanks,
     * bullets array, map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position for player
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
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
            // Simple initialization - in a real game these would be placed
            // at random positions away from the player
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }

    /**
     * Main game loop that runs the game.
     * This method controls the flow of the game by updating game state,
     * handling input, checking collisions, and rendering (in a more complex implementation).
     */
    public void run() {
        // Game loop - simplified for this implementation
        // In a real game, this would run continuously until game over
        
        // Move player tank
        player.move();
        
        // Move enemy tanks (simple AI)
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Fire bullets (player and enemies)
        firePlayerBullet();
        fireEnemyBullets();
        
        // Move all bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Handles player bullet firing.
     * Creates a new bullet and adds it to the bullets array.
     */
    private void firePlayerBullet() {
        // Simple firing logic - in a real game this would be triggered by input
        Bullet bullet = player.fire();
        if (bullet != null) {
            addBullet(bullet);
        }
    }

    /**
     * Handles enemy bullet firing.
     * Each enemy has a chance to fire a bullet.
     */
    private void fireEnemyBullets() {
        for (Tank enemy : enemies) {
            if (enemy != null) {
                // Simple firing logic - in a real game this would be more sophisticated
                Bullet bullet = enemy.fire();
                if (bullet != null) {
                    addBullet(bullet);
                }
            }
        }
    }

    /**
     * Adds a bullet to the bullets array.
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
     * Moves all active bullets.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }

    /**
     * Detects collisions between game entities.
     * This method checks collisions between bullets, tanks, and map boundaries.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Check collisions between tanks and map boundaries
        collisionDetector.detectBoundaryCollisions(enemies, map);
        collisionDetector.detectBoundaryCollisions(new Tank[]{player}, map);
        
        // Check collisions between bullets and map boundaries
        collisionDetector.detectBoundaryCollisions(bullets, map);
    }
}