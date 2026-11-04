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
        this.player = new Tank(400, 300); // Center position
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize map and game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemies
        initializeEnemies();
    }
    
    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Generate random position within map boundaries
            int x = (int) (Math.random() * (map.getBoundaries().width - 50) + 25);
            int y = (int) (Math.random() * (map.getBoundaries().height - 50) + 25);
            this.enemies[i] = new Tank(x, y);
        }
    }
    
    /**
     * Main game loop that controls the flow of the game.
     * Continuously updates game state and renders the game.
     */
    public void run() {
        // Simple game loop - in a real implementation this would be more sophisticated
        // and handle timing, rendering, input processing etc.
        while (true) {
            update();
            
            // Small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by moving entities and checking for collisions.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move all enemy tanks (simple AI)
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
        
        // Check for collisions
        checkCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Checks for collisions between game entities.
     * Handles bullet-enemy, bullet-player, and tank-map boundary collisions.
     */
    private void checkCollisions() {
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) continue;
                
                if (collisionDetector.isColliding(bullet, enemy)) {
                    // Remove bullet and enemy on collision
                    bullets[i] = null;
                    enemies[j] = null;
                    
                    // Update score
                    scoreBoard.addScore(10);
                    break;
                }
            }
        }
        
        // Check collisions between bullets and player
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            if (collisionDetector.isColliding(bullet, player)) {
                // Remove bullet on collision with player
                // In a real game, this would damage the player
                bullets[findBulletIndex(bullet)] = null;
                break;
            }
        }
        
        // Check collisions between tanks and map boundaries
        // Player tank
        if (player != null) {
            collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
        }
        
        // Enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                collisionDetector.checkBoundaryCollision(enemy, map.getBoundaries());
            }
        }
    }
    
    /**
     * Finds the index of a bullet in the bullets array.
     * 
     * @param bullet The bullet to find
     * @return Index of the bullet or -1 if not found
     */
    private int findBulletIndex(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                return i;
            }
        }
        return -1;
    }
}