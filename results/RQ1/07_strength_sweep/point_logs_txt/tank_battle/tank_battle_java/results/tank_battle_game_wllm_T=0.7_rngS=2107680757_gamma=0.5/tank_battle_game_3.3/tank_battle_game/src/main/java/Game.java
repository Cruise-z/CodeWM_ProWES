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

    // Game constants
    private static final int MAX_BULLETS = 100;
    private static final int MAX_ENEMIES = 10;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Player starts at position (100, 100)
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
            // Simple initialization - in a real game these would be placed more strategically
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Continuously updates game state until the game ends.
     */
    public void run() {
        // Game loop
        while (!isGameOver()) {
            update();
            render();
            
            // Small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over logic
        endGame();
    }

    /**
     * Updates the game state including movement, firing, and collision detection.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move all enemy tanks (simple AI)
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move all bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Renders the current game state.
     * In a full implementation, this would handle drawing graphics.
     */
    private void render() {
        // In a real implementation, this would render the game state to screen
        // For now, we just print some basic info
        System.out.println("Player Health: " + player.getHealth());
        System.out.println("Score: " + scoreBoard.getScore());
    }

    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player
                if (collisionDetector.isColliding(bullets[i], player)) {
                    player.takeDamage(10);
                    removeBullet(i);
                }
                
                // Check collision with enemies
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && collisionDetector.isColliding(bullets[i], enemies[j])) {
                        enemies[j].takeDamage(20);
                        removeBullet(i);
                        scoreBoard.addScore(100);
                        break;
                    }
                }
            }
        }
        
        // Check collisions with map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                if (collisionDetector.isOutOfBounds(bullet, map.getBoundaries())) {
                    removeBullet(bullet);
                }
            }
        }
    }

    /**
     * Checks if the game has ended based on win/lose conditions.
     *
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game over if player is destroyed or all enemies are destroyed
        return player.getHealth() <= 0 || areAllEnemiesDestroyed();
    }

    /**
     * Checks if all enemy tanks have been destroyed.
     *
     * @return true if all enemies are destroyed, false otherwise
     */
    private boolean areAllEnemiesDestroyed() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Ends the game and displays final results.
     */
    private void endGame() {
        System.out.println("Game Over!");
        System.out.println("Final Score: " + scoreBoard.getScore());
    }

    /**
     * Removes a bullet from the array at the specified index.
     *
     * @param index Index of the bullet to remove
     */
    private void removeBullet(int index) {
        if (index >= 0 && index < bullets.length) {
            bullets[index] = null;
        }
    }

    /**
     * Removes a bullet object from the array.
     *
     * @param bullet Bullet to remove
     */
    private void removeBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                removeBullet(i);
                break;
            }
        }
    }
}