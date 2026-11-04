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
     * Controls the flow of the game by updating positions, checking collisions,
     * and managing scores.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move player tank
        player.move();
        
        // Fire bullets from player
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Add bullet to bullets array (simplified)
            addBullet(playerBullet);
        }
        
        // Move all enemies
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Adds a bullet to the bullets array.
     * 
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        // Find first available slot in bullets array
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
    private void moveAllBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }
}