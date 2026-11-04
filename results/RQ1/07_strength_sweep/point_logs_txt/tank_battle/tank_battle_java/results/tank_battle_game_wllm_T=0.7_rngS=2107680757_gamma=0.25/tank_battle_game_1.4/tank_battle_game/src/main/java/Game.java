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

            // Update enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }

            // Update bullets
            updateBullets();

            // Detect collisions
            collisionDetector.detectCollisions(player, enemies, bullets, map);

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

        // Game over logic
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Updates the positions of all active bullets.
     * Removes bullets that go out of bounds or hit something.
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
     * Checks if the game has ended.
     * Currently returns false to simulate an infinite game loop.
     * In a real implementation, this would check for win/lose conditions.
     *
     * @return true if game is over, false otherwise
     */
    private boolean isGameOver() {
        // Simple implementation - game never ends
        // In a real game, this would check for win/lose conditions
        return false;
    }
}