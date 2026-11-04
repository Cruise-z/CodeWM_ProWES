/**
 * Game class orchestrates the game lifecycle and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game loop.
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
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Player starts at position (100, 100)
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemy tanks
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200);
        }

        // Initialize bullets array
        for (int i = 0; i < MAX_BULLETS; i++) {
            this.bullets[i] = null;
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Continuously updates game state until the game ends.
     */
    public void run() {
        // Game loop
        while (!isGameOver()) {
            // Update player tank
            player.move();

            // Update enemy tanks (simple AI)
            updateEnemies();

            // Update bullets
            updateBullets();

            // Detect collisions
            detectCollisions();

            // Update score
            scoreBoard.updateScore();

            // Small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the positions of enemy tanks.
     * Simple AI that moves enemies towards the player.
     */
    private void updateEnemies() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                enemy.moveTowards(player);
            }
        }
    }

    /**
     * Updates the positions of all active bullets.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullet if it goes out of bounds
                if (!map.getBoundaries().contains(bullets[i].getPosition())) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Detects and handles collisions between game entities.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player tank
                if (player.getHealth() > 0 && 
                    collisionDetector.isColliding(bullets[i], player)) {
                    player.takeDamage(10);
                    bullets[i] = null;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && enemies[j].getHealth() > 0 &&
                        collisionDetector.isColliding(bullets[i], enemies[j])) {
                        enemies[j].takeDamage(20);
                        bullets[i] = null;
                        
                        // Update score when enemy is hit
                        scoreBoard.addPoints(100);
                        break;
                    }
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions();
    }

    /**
     * Checks if tanks collide with map boundaries.
     */
    private void checkTankBoundaryCollisions() {
        // Check player tank
        if (player.getHealth() > 0) {
            collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
        }
        
        // Check enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                collisionDetector.checkBoundaryCollision(enemy, map.getBoundaries());
            }
        }
    }

    /**
     * Determines if the game has ended.
     * 
     * @return true if game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player is destroyed or all enemies are destroyed
        boolean playerDestroyed = player.getHealth() <= 0;
        boolean allEnemiesDestroyed = true;
        
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                allEnemiesDestroyed = false;
                break;
            }
        }
        
        return playerDestroyed || allEnemiesDestroyed;
    }
}