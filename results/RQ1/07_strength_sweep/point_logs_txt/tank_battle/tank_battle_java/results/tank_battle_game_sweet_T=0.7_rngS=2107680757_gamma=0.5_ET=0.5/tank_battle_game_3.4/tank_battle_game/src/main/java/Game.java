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
    
    // Game systems
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;
    
    // Game state
    private boolean isRunning;
    
    /**
     * Constructor initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Default position for player
        this.enemies = new Tank[3];  // Create 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0];  // Initially no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Starts the main game loop.
     * This method controls the flow of the game including updating
     * positions, checking collisions, and rendering (simulated).
     */
    public void run() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Handle player firing
            Bullet playerBullet = player.fire();
            if (playerBullet != null) {
                // Add bullet to array
                Bullet[] newBullets = new Bullet[bullets.length + 1];
                System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
                newBullets[bullets.length] = playerBullet;
                bullets = newBullets;
            }
            
            // Update all bullets
            for (int i = 0; i < bullets.length; i++) {
                bullets[i].move();
            }
            
            // Detect collisions
            collisionDetector.detectCollisions(bullets, enemies, player, map);
            
            // Update score based on collisions
            scoreBoard.updateScore();
            
            // Simulate frame delay
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}