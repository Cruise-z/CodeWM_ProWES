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
        this.player = new Tank(100, 100, 50); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200, 30);
        }
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs until the game ends.
     * Controls the flow of the game by updating positions, checking collisions,
     * and managing the score.
     */
    public void run() {
        // In a real implementation, this would contain a proper game loop
        // For now, we'll simulate a simple execution
        
        // Move player tank
        player.move();
        
        // Player fires a bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move all bullets
        moveBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Update score based on collisions
        scoreBoard.updateScore(collisionDetector.getCollisions());
    }

    /**
     * Adds a bullet to the game's bullet array.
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
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }
}