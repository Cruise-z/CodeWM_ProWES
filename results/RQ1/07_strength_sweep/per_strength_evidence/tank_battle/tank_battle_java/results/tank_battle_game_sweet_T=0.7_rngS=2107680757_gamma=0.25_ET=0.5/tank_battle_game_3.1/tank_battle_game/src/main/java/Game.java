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
    
    // Game systems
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
        this.player = new Tank(100, 100); // Default position for player
        this.enemies = new Tank[MAX_ENEMIES];
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200); // Spawn enemies at different positions
        }
        
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        
        // Initialize game systems
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Main game loop that runs the game until completion.
     * This method handles updating game state, processing input, 
     * detecting collisions, and updating the score.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // that continuously updates the game state
        
        // For now, we'll simulate a basic game flow:
        // 1. Move player tank
        player.move();
        
        // 2. Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // 3. Fire bullets (simplified for this example)
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Add bullet to active bullets array
            addBullet(playerBullet);
        }
        
        // 4. Move all bullets
        moveAllBullets();
        
        // 5. Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // 6. Update score based on collisions
        scoreBoard.updateScore(collisionDetector.getCollisions());
    }
    
    /**
     * Adds a bullet to the active bullets array.
     * 
     * @param bullet The bullet to add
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
    private void moveAllBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }
}