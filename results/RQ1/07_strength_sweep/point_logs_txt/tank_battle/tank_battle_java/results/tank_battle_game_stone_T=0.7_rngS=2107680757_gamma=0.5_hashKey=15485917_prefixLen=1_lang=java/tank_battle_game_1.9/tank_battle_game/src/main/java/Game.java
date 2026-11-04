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
    
    // Game systems
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;
    
    // Game state
    private boolean isRunning;
    
    /**
     * Default constructor initializes the game components.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Start position for player
        this.enemies = new Tank[3];  // Initialize 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0];  // Start with no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Main game loop that runs the game until it's stopped.
     * This method orchestrates the game flow by updating entities,
     * checking collisions, and managing scores.
     */
    public void run() {
        // Mark game as running
        this.isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Handle player shooting
            Bullet newBullet = player.fire();
            if (newBullet != null) {
                // Add new bullet to array
                Bullet[] newBullets = new Bullet[bullets.length + 1];
                System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
                newBullets[bullets.length] = newBullet;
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
            
            // Simple delay to control game speed (in a real game, this would be more sophisticated)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}