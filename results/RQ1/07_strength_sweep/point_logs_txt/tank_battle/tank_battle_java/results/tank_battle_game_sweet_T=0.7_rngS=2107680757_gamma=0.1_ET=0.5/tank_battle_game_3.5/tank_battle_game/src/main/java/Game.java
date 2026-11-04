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
     * Sets up the player tank, enemy tanks, map boundaries,
     * collision detector, and score board.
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
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30, 30);
        }
    }

    /**
     * Main game loop that runs until the game ends.
     * This method handles updating game state, checking collisions,
     * and managing the overall game flow.
     */
    public void run() {
        // Game loop
        while (true) {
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

            // Simple delay to control game speed (in a real game, this would be more sophisticated)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the position of all active bullets in the game.
     * Removes bullets that have gone off-screen or hit something.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that go off-screen or are no longer active
                if (isOffScreen(bullets[i]) || !bullets[i].isActive()) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Checks if a bullet has gone off the screen boundaries.
     *
     * @param bullet the bullet to check
     * @return true if the bullet is off-screen, false otherwise
     */
    private boolean isOffScreen(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is outside boundaries
        return bullet.getX() < boundaries.x || 
               bullet.getY() < boundaries.y || 
               bullet.getX() > boundaries.x + boundaries.width || 
               bullet.getY() > boundaries.y + boundaries.height;
    }
}