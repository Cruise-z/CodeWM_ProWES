/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle including initialization, updating game state,
 * detecting collisions, and managing the score.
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
    
    // Game configuration
    private static final int MAX_BULLETS = 100;
    private static final int MAX_ENEMIES = 10;
    
    /**
     * Constructor for Game class.
     * Initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize game systems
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
            // Simple initialization - in a real game this would be more sophisticated
            enemies[i] = new Tank(200 + i * 50, 200 + i * 30, 30);
        }
    }
    
    /**
     * Main game loop that controls the flow of the game.
     * Updates game state, handles input, detects collisions, and renders the game.
     */
    public void run() {
        // Game loop - simplified for this example
        // In a real implementation, this would typically be a continuous loop
        // with proper timing and input handling
        
        // Example of basic game flow:
        // 1. Update player position (movement)
        player.move();
        
        // 2. Player fires bullet (simplified)
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // 3. Update all bullets
        updateBullets();
        
        // 4. Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // 5. Update score based on collisions
        scoreBoard.updateScore(collisionDetector.getCollisions());
        
        // 6. Check game over conditions (simplified)
        checkGameOver();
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
     * Updates the position of all active bullets in the game.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }
    
    /**
     * Checks if the game should end based on win/lose conditions.
     * In this simple implementation, just prints a message.
     */
    private void checkGameOver() {
        // Simple win/lose condition checking
        boolean allEnemiesDefeated = true;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                allEnemiesDefeated = false;
                break;
            }
        }
        
        if (allEnemiesDefeated) {
            System.out.println("Game Over - You Win!");
        } else if (player.getHealth() <= 0) {
            System.out.println("Game Over - You Lose!");
        }
    }
}