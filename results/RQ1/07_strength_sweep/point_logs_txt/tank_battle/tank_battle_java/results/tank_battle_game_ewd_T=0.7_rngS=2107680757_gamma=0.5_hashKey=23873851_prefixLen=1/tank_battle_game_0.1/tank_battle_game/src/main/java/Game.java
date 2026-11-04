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
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemy tanks
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Updates game state, handles input, detects collisions, and manages scoring.
     */
    public void run() {
        // Game loop - continues until interrupted or game ends
        while (true) {
            // Move player tank (in a real implementation, this would handle input)
            player.move();
            
            // Move enemy tanks (simple AI movement)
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
            
            // Detect collisions between game entities
            collisionDetector.detectCollisions(player, enemies, bullets, map);
            
            // Update score based on game events
            scoreBoard.updateScore();
            
            // Simple delay to control game speed (in a real implementation, 
            // this would use proper timing mechanisms)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}