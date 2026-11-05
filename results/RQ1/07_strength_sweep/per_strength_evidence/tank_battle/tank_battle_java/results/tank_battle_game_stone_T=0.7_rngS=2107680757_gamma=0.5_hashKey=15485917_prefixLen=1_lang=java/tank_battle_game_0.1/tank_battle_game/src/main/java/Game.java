/**
 * Game class orchestrates the main game loop and manages game entities.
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
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Player starts at position (100, 100)
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize map and game systems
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
            // Generate random position for each enemy
            int x = (int) (Math.random() * 400) + 200;  // Random x between 200 and 600
            int y = (int) (Math.random() * 300) + 50;   // Random y between 50 and 350
            this.enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that runs until the game ends.
     * Handles updating game state, checking collisions, and rendering.
     */
    public void run() {
        // Game loop continues until game over condition is met
        boolean gameRunning = true;
        while (gameRunning) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Update bullets
            updateBullets();
            
            // Check for collisions
            checkCollisions();
            
            // Update score
            scoreBoard.updateScore();
            
            // Simple delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the position of all active bullets.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullet if it goes out of bounds
                if (!map.getBoundaries().contains(bullets[i].getX(), bullets[i].getY())) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Checks for collisions between game entities.
     */
    private void checkCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player tank
                if (collisionDetector.isColliding(bullets[i], player)) {
                    // Handle player hit
                    player.takeDamage(10);
                    bullets[i] = null;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && collisionDetector.isColliding(bullets[i], enemies[j])) {
                        // Handle enemy hit
                        enemies[j].takeDamage(10);
                        bullets[i] = null;
                        
                        // Remove dead enemies
                        if (enemies[j].getHealth() <= 0) {
                            enemies[j] = null;
                            scoreBoard.addScore(100);
                        }
                        break;
                    }
                }
            }
        }
    }
}