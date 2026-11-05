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
        // For now, we just print some basic information
        System.out.println("Player Health: " + player.getHealth());
        System.out.println("Score: " + scoreBoard.getScore());
    }

    /**
     * Detects and handles collisions between game entities.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check collision with player
                if (collisionDetector.isColliding(bullet, player)) {
                    player.takeDamage(10);
                    removeBullet(i);
                    continue;
                }
                
                // Check collision with enemies
                for (int j = 0; j < enemies.length; j++) {
                    Tank enemy = enemies[j];
                    if (enemy != null && collisionDetector.isColliding(bullet, enemy)) {
                        enemy.takeDamage(25);
                        removeBullet(i);
                        
                        // Remove enemy if dead
                        if (enemy.getHealth() <= 0) {
                            enemies[j] = null;
                            scoreBoard.addScore(100);
                        }
                        break;
                    }
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        if (player != null) {
            collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
        }
        
        for (Tank enemy : enemies) {
            if (enemy != null) {
                collisionDetector.checkBoundaryCollision(enemy, map.getBoundaries());
            }
        }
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
     * Checks if the game is over.
     * 
     * @return true if the game should end, false otherwise
     */
    private boolean isGameOver() {
        // Game over if player is dead or all enemies are destroyed
        return player.getHealth() <= 0 || areAllEnemiesDead();
    }

    /**
     * Checks if all enemy tanks are dead.
     * 
     * @return true if all enemies are dead, false otherwise
     */
    private boolean areAllEnemiesDead() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Handles game over logic.
     */
    private void endGame() {
        System.out.println("Game Over!");
        System.out.println("Final Score: " + scoreBoard.getScore());
    }
}