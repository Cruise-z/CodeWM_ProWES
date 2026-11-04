/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement, firing, collision detection, and scoring.
 */
public class Game {
    // Game entities
    private final Tank player;
    private final Tank[] enemies;
    private Bullet[] bullets;
    private final Map map;
    private final CollisionDetector collisionDetector;
    private final ScoreBoard scoreBoard;

    /**
     * Constructor initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Player starts at position (100, 100)
        this.enemies = new Tank[]{
            new Tank(500, 500),
            new Tank(300, 200)
        };
        this.bullets = new Bullet[0];  // Initially no bullets
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that controls the flow of the game.
     * It handles player input, updates game state, detects collisions,
     * and updates the score board.
     */
    public void run() {
        // Simulate a simple game loop
        for (int i = 0; i < 10; i++) {  // Run for 10 iterations for demo purposes
            // Move player tank
            player.move();
            
            // Move enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Fire bullets (player fires once per iteration)
            Bullet newBullet = player.fire();
            if (newBullet != null) {
                // Add new bullet to the array
                Bullet[] newBullets = new Bullet[bullets.length + 1];
                System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
                newBullets[bullets.length] = newBullet;
                bullets = newBullets;
            }
            
            // Move all bullets
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    bullet.move();
                }
            }
            
            // Detect collisions
            collisionDetector.detectCollisions(player, enemies, bullets, map);
            
            // Update score board
            scoreBoard.updateScore();
        }
    }
}