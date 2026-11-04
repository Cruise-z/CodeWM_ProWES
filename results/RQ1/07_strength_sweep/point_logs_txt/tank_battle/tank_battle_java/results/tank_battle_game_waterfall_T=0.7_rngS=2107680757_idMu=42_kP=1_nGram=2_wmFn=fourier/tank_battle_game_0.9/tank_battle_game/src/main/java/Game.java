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
     * Sets up the player tank, enemy tanks, map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 10); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200, 10);
        }
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs the game.
     * Continuously updates game state until the game ends.
     */
    public void run() {
        // Game loop
        while (!isGameOver()) {
            // Update game state
            updateGameState();
            
            // Render game (in a real implementation, this would handle drawing)
            render();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over - display final score
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Updates the state of all game entities.
     * Handles tank movement, bullet movement, and collision detection.
     */
    private void updateGameState() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                enemy.move();
            }
        }
        
        // Fire bullets (simplified logic for demo)
        if (Math.random() > 0.95) { // 5% chance to fire
            Bullet bullet = player.fire();
            if (bullet != null) {
                addBullet(bullet);
            }
        }
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that go out of bounds
                if (!map.getBoundaries().contains(bullets[i].getX(), bullets[i].getY())) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Adds a new bullet to the game.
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
     * Detects collisions between game entities.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player tank
                if (player.getHealth() > 0 && 
                    collisionDetector.isColliding(bullets[i], player)) {
                    player.takeDamage(1);
                    bullets[i] = null; // Remove bullet on hit
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && enemies[j].getHealth() > 0 &&
                        collisionDetector.isColliding(bullets[i], enemies[j])) {
                        enemies[j].takeDamage(1);
                        bullets[i] = null; // Remove bullet on hit
                        scoreBoard.addPoints(10);
                        break;
                    }
                }
            }
        }
    }

    /**
     * Renders the current game state.
     * In a real implementation, this would handle drawing operations.
     */
    private void render() {
        // In a real implementation, this method would handle rendering
        // For now, just print basic information
        System.out.println("Player Health: " + player.getHealth());
        System.out.println("Score: " + scoreBoard.getScore());
    }

    /**
     * Checks if the game is over.
     * 
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player health reaches zero or all enemies are destroyed
        if (player.getHealth() <= 0) {
            return true;
        }
        
        // Check if all enemies are destroyed
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                return false;
            }
        }
        
        return true;
    }
}