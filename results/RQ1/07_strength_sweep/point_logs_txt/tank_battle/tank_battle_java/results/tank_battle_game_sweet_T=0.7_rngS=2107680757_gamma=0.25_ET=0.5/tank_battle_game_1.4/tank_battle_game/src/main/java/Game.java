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
            
            // Render game state (in a real implementation, this would render to screen)
            render();
            
            // Small delay to control game speed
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
     * Updates the game state.
     * Handles player input, moves entities, detects collisions, and updates scores.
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
     * In a real implementation, this would draw to a graphical interface.
     */
    private void render() {
        // In a real implementation, this would render the game state to screen
        // For now, we'll just print some basic info
        System.out.println("Player Health: " + player.getHealth());
        System.out.println("Score: " + scoreBoard.getScore());
    }

    /**
     * Checks if the game is over.
     * The game ends when the player's tank is destroyed or all enemies are destroyed.
     *
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends if player is dead
        if (player.getHealth() <= 0) {
            return true;
        }
        
        // Game also ends if all enemies are destroyed
        boolean allEnemiesDestroyed = true;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                allEnemiesDestroyed = false;
                break;
            }
        }
        
        return allEnemiesDestroyed;
    }
}