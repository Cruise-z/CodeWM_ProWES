/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score tracking.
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
     * Default constructor initializes the game with default settings.
     */
    public Game() {
        // Initialize game components
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize player tank
        this.player = new Tank(100, 100, 10); // x, y, health
        
        // Initialize enemy tanks
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(500 + i * 100, 50, 10);
        }
        
        // Initialize bullets array
        this.bullets = new Bullet[100]; // Maximum 100 bullets at once
        
        // Set initial game state
        this.isRunning = true;
    }
    
    /**
     * Main game loop that runs until the game is stopped.
     */
    public void run() {
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation this would handle display)
            render();
            
            // Control game speed
            try {
                Thread.sleep(100); // 10 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including tank movements, bullet movements,
     * collision detection, and score updates.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Update score based on collisions
        scoreBoard.updateScore();
    }
    
    /**
     * Handles movement of all active bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that go out of bounds or hit something
                if (!map.getBoundaries().contains(bullets[i].getX(), bullets[i].getY())) {
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics/display.
     */
    private void render() {
        // In a real implementation, this would draw the game elements
        // For now, we just print a simple status
        System.out.println("Game running...");
    }
}