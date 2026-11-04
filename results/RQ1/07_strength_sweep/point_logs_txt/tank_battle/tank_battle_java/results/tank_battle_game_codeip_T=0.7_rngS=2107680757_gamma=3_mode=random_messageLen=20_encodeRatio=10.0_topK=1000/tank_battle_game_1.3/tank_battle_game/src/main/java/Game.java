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
     * 5. Render (in a graphical context)
     */
    public void run() {
        // In a real implementation, this would contain a loop
        // that continues until game over condition
        
        // For now, we'll simulate one tick of the game
        updateGameState();
    }

    /**
     * Updates the state of all game entities.
     * Moves tanks, bullets, and handles firing actions.
     */
    private void updateGameState() {
        // Move player tank (example movement logic)
        player.move();
        
        // Player fires bullet (example firing logic)
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move all enemy tanks (simple AI behavior)
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
                // Enemy randomly fires sometimes
                if (Math.random() > 0.9) { // 10% chance to fire each turn
                    Bullet enemyBullet = enemy.fire();
                    if (enemyBullet != null) {
                        addBullet(enemyBullet);
                    }
                }
            }
        }
        
        // Move all bullets
        moveBullets();
        
        // Detect collisions between bullets and tanks
        detectCollisions();
        
        // Update score based on game events
        scoreBoard.updateScore();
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

    /**
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that go out of bounds
                if (!isWithinMapBounds(bullets[i])) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if bullet is within map bounds, false otherwise
     */
    private boolean isWithinMapBounds(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }

    /**
     * Detects collisions between game entities and handles responses.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
    }
}