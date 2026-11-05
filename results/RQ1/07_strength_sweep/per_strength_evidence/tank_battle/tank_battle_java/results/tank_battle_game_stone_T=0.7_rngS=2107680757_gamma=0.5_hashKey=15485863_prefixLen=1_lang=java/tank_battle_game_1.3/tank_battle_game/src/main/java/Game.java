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
    
    // Game constants
    private static final int MAX_BULLETS = 100;
    private static final int MAX_ENEMIES = 10;
    
    /**
     * Constructor for the Game class.
     * Initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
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
     * Initializes the enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Simple initialization - in a real game this would be more sophisticated
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }
    
    /**
     * Main game loop.
     * Runs the game until it's explicitly stopped.
     */
    public void run() {
        // In a real implementation, this would contain a proper game loop
        // with update, render, and input handling
        
        // For now, we'll simulate a simple game flow
        simulateGameStep();
    }
    
    /**
     * Simulates a single step of the game.
     * This method demonstrates the coordination between game components.
     */
    private void simulateGameStep() {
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
     * Adds a bullet to the active bullets array.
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
     * Moves all active bullets.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }
}