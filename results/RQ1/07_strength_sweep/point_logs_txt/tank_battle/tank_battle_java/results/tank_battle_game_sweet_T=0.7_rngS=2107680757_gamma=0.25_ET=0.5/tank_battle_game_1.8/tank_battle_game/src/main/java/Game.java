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
     * In each iteration:
     * 1. Move player tank
     * 2. Move all bullets
     * 3. Detect collisions
     * 4. Update score
     * 5. Check game over condition
     */
    public void run() {
        // Simple game loop - in a real implementation this would be more sophisticated
        // and handle timing, input, rendering, etc.
        boolean gameRunning = true;
        
        while (gameRunning) {
            // Move player tank
            player.move();
            
            // Move all bullets
            moveAllBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(player, enemies, bullets, map);
            
            // Update score
            scoreBoard.updateScore();
            
            // Check if game should end (simplified condition)
            if (player.getHealth() <= 0) {
                gameRunning = false;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Moves all active bullets in the game.
     * Iterates through all bullets and calls their move method.
     */
    private void moveAllBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }
}