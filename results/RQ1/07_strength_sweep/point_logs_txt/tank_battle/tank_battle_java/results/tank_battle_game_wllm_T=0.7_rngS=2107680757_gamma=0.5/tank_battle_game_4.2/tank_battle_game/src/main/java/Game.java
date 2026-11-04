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
        // In a full implementation, this would render the game state
        // For now, we just print some debug information
        System.out.println("Rendering game state...");
        System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Number of bullets: " + countBullets());
    }

    /**
     * Detects collisions between game entities.
     * Handles collisions between bullets and tanks, as well as bullets and map boundaries.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check collision with player
                if (player != null && collisionDetector.isColliding(bullet, player)) {
                    player.takeDamage(10);
                    removeBullet(i);
                    continue;
                }
                
                // Check collision with enemies
                for (int j = 0; j < enemies.length; j++) {
                    Tank enemy = enemies[j];
                    if (enemy != null && collisionDetector.isColliding(bullet, enemy)) {
                        enemy.takeDamage(20);
                        removeBullet(i);
                        scoreBoard.addScore(100);
                        break;
                    }
                }
                
                // Check collision with map boundaries
                if (collisionDetector.isCollidingWithBoundary(bullet, map.getBoundaries())) {
                    removeBullet(i);
                }
            }
        }
        
        // Remove destroyed enemies
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && enemies[i].getHealth() <= 0) {
                enemies[i] = null;
            }
        }
    }

    /**
     * Checks if the game is over.
     * 
     * @return true if the game should end, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player is destroyed or all enemies are destroyed
        return player == null || player.getHealth() <= 0;
    }

    /**
     * Ends the game and displays final score.
     */
    private void endGame() {
        System.out.println("Game Over!");
        System.out.println("Final Score: " + scoreBoard.getScore());
    }

    /**
     * Counts the number of active bullets.
     * 
     * @return number of non-null bullets
     */
    private int countBullets() {
        int count = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Removes a bullet at the specified index.
     * 
     * @param index index of the bullet to remove
     */
    private void removeBullet(int index) {
        if (index >= 0 && index < bullets.length) {
            bullets[index] = null;
        }
    }
}