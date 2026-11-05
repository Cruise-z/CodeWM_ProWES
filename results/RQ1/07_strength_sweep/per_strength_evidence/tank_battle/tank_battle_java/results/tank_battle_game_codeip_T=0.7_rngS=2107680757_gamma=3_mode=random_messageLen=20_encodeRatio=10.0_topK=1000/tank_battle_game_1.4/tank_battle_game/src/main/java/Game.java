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
     * Sets up the player tank, enemy tanks, map boundaries,
     * collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Start position for player
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize map with default boundaries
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
            int y = 200 + (i % 2) * 100;
            this.enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Executes one iteration of the game cycle:
     * 1. Process input
     * 2. Update game state
     * 3. Detect collisions
     * 4. Update scores
     * 5. Render (in a GUI environment)
     */
    public void run() {
        // In a real implementation, this would contain a continuous loop
        // For this exercise, we'll simulate one game tick
        
        // Move player tank (this would normally be driven by input)
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Fire bullets (simplified - in reality this would depend on input)
        firePlayerBullet();
        
        // Move all bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Handles player bullet firing.
     * Creates a new bullet at the player's position and adds it to the bullet array.
     */
    private void firePlayerBullet() {
        Bullet bullet = player.fire();
        if (bullet != null) {
            addBullet(bullet);
        }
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
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }

    /**
     * Detects collisions between game entities.
     * Uses the collision detector to check for collisions
     * between bullets, tanks, and map boundaries.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player tank (if not the player's own bullet)
                if (!isPlayersBullet(bullets[i])) {
                    collisionDetector.checkTankCollision(bullets[i], player);
                }
                
                // Check collisions with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && !isPlayersBullet(bullets[i])) {
                        collisionDetector.checkTankCollision(bullets[i], enemy);
                    }
                }
                
                // Check collision with map boundaries
                collisionDetector.checkBoundaryCollision(bullets[i], map.getBoundaries());
            }
        }
        
        // Check collisions between tanks and map boundaries
        collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
        for (Tank enemy : enemies) {
            if (enemy != null) {
                collisionDetector.checkBoundaryCollision(enemy, map.getBoundaries());
            }
        }
    }

    /**
     * Checks if a bullet belongs to the player.
     * 
     * @param bullet the bullet to check
     * @return true if the bullet belongs to the player, false otherwise
     */
    private boolean isPlayersBullet(Bullet bullet) {
        // Simplified check - in a real game, this would use object identity or tags
        return bullet != null && bullet.getX() >= player.getX() - 50 && bullet.getX() <= player.getX() + 50;
    }
}