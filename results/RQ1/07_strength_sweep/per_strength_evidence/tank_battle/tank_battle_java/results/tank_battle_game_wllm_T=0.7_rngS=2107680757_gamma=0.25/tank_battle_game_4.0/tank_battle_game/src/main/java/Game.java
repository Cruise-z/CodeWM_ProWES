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
            // Simple placement - in a real game this would be more sophisticated
            int x = 50 + i * 100;
            int y = 50;
            this.enemies[i] = new Tank(x, y);
        }
    }
    
    /**
     * Main game loop that runs the game.
     * Continuously updates game state and renders the game.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // with timing and rendering logic
        
        // For now, we'll simulate a basic game flow
        simulateGameFlow();
    }
    
    /**
     * Simulates a basic game flow including player actions and enemy updates.
     */
    private void simulateGameFlow() {
        // Move player tank
        player.move();
        
        // Player fires a bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move all enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
                
                // Enemy fires randomly
                if (Math.random() > 0.9) { // 10% chance to fire
                    Bullet enemyBullet = enemy.fire();
                    if (enemyBullet != null) {
                        addBullet(enemyBullet);
                    }
                }
            }
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Adds a bullet to the game's bullet array.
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
    
    /**
     * Detects collisions between game entities.
     * Checks collisions between bullets and tanks, and between tanks and map boundaries.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player tank
                if (collisionDetector.isColliding(bullets[i], player)) {
                    // Handle collision (e.g., reduce player health)
                    player.takeDamage();
                    bullets[i] = null; // Remove bullet
                    continue;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && collisionDetector.isColliding(bullets[i], enemies[j])) {
                        // Handle collision (e.g., reduce enemy health)
                        enemies[j].takeDamage();
                        bullets[i] = null; // Remove bullet
                        scoreBoard.addPoints(10); // Add points for destroying enemy
                        break;
                    }
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions();
    }
    
    /**
     * Checks if tanks collide with map boundaries.
     */
    private void checkTankBoundaryCollisions() {
        // Check player tank
        if (player != null) {
            collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
        }
        
        // Check enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                collisionDetector.checkBoundaryCollision(enemy, map.getBoundaries());
            }
        }
    }
}