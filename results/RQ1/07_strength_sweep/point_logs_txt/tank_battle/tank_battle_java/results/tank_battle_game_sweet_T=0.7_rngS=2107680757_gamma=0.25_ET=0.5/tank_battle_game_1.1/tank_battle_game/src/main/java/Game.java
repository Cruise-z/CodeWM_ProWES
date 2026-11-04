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
     * Constructor for the Game class.
     * Initializes all game components including player tank, enemy tanks,
     * map boundaries, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemy tanks
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 100, 50, 30);
        }
    }

    /**
     * Main game loop.
     * Runs the game until it's over.
     */
    public void run() {
        // Game loop
        while (!isGameOver()) {
            // Update game state
            update();
            
            // Render game state (in a real implementation, this would handle rendering)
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
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Updates the game state.
     * Handles movement, shooting, collision detection, and score updates.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks (simple AI)
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                enemy.move();
            }
        }
        
        // Move bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Update score based on collisions
        scoreBoard.updateScore(collisionDetector.getCollisions());
    }

    /**
     * Renders the current game state.
     * In a real implementation, this would handle visual rendering.
     */
    private void render() {
        // Placeholder for rendering logic
        // In a real implementation, this would draw the game state
        System.out.println("Rendering game state...");
    }

    /**
     * Checks if the game is over.
     * 
     * @return true if game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player tank is destroyed or all enemies are destroyed
        return player.getHealth() <= 0 || areAllEnemiesDestroyed();
    }

    /**
     * Checks if all enemy tanks are destroyed.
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
}