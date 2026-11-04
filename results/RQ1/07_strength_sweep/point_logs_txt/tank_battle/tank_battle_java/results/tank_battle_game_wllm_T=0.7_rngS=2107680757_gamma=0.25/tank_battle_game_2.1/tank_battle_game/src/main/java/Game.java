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
        
        // Initialize enemies
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200);
        }
        
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs the game until completion.
     * Handles updating game state, checking collisions, and updating scores.
     */
    public void run() {
        // Game loop simulation
        for (int i = 0; i < 10; i++) {  // Simulate 10 game steps for testing
            // Move player tank
            player.move();
            
            // Move enemies
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Fire bullets (simple simulation)
            Bullet playerBullet = player.fire();
            if (playerBullet != null) {
                bullets[0] = playerBullet;
            }
            
            // Move bullets
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    bullet.move();
                }
            }
            
            // Detect collisions
            collisionDetector.detectCollisions(bullets, enemies, player, map);
            
            // Update score
            scoreBoard.updateScore();
        }
    }
}