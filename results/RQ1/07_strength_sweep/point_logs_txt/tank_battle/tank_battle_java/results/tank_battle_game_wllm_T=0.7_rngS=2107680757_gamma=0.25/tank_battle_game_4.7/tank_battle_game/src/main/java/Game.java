/**
 * Game class orchestrates the game lifecycle and manages all game entities.
 * This class handles the game loop, updates game state, and coordinates
 * interactions between different game components.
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
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;
    
    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries,
     * collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(400, 300); // Centered position
        this.enemies = new Tank[MAX_ENEMIES];
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(100 + i * 100, 100);
        }
        
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        
        // Initialize game systems
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Main game loop that controls the flow of the game.
     * Continuously updates game state and renders the game.
     */
    public void run() {
        // Game loop
        while (true) {
            // Update player tank
            player.move();
            
            // Update enemy tanks (simple AI)
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Update bullets
            updateBullets();
            
            // Detect collisions
            detectCollisions();
            
            // Update score
            scoreBoard.updateScore();
            
            // Simple delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the positions of all active bullets.
     * Removes bullets that go out of bounds or have hit something.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that go out of bounds
                if (!map.getBoundaries().contains(bullets[i].getX(), bullets[i].getY())) {
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Detects collisions between game entities.
     * Handles bullet-enemy, bullet-player, and tank-map boundary collisions.
     */
    private void detectCollisions() {
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && 
                        collisionDetector.isColliding(bullets[i], enemies[j])) {
                        
                        // Remove both bullet and enemy
                        bullets[i] = null;
                        enemies[j] = null;
                        
                        // Update score
                        scoreBoard.addScore(100);
                        break;
                    }
                }
            }
        }
        
        // Check collisions between player and enemies
        for (Tank enemy : enemies) {
            if (enemy != null && collisionDetector.isColliding(player, enemy)) {
                // Handle player hit
                player.takeDamage(10);
                enemy.takeDamage(10);
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                if (collisionDetector.isColliding(bullets[i], map)) {
                    bullets[i] = null;
                }
            }
        }
    }
}