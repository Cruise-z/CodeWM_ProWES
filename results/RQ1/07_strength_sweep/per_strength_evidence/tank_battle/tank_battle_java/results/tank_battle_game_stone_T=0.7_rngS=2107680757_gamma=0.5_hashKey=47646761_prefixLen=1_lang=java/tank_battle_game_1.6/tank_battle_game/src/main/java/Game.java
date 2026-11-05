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
     * Constructor for the Game class.
     * Initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Default position for player tank
        this.enemies = new Tank[3];  // Initialize array for enemy tanks
        this.bullets = new Bullet[100];  // Initialize array for bullets
        
        // Create enemy tanks at different positions
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * handling input, processing collisions, and rendering (in a real implementation).
     */
    public void run() {
        // Mark the game as running
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update game entities
            update();
            
            // Process collisions
            processCollisions();
            
            // Update score board
            scoreBoard.updateScore();
            
            // Simulate frame delay (in a real implementation, this would be replaced
            // with actual game timing mechanisms)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the state of all game entities.
     * Moves tanks and bullets, handles player input, etc.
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
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
        
        // Handle player firing
        if (Math.random() < 0.05) {  // 5% chance to fire each frame
            Bullet bullet = player.fire();
            if (bullet != null) {
                // Add bullet to bullet array
                for (int i = 0; i < bullets.length; i++) {
                    if (bullets[i] == null) {
                        bullets[i] = bullet;
                        break;
                    }
                }
            }
        }
        
        // Handle enemy firing
        for (Tank enemy : enemies) {
            if (enemy != null && Math.random() < 0.02) {  // 2% chance to fire each frame
                Bullet bullet = enemy.fire();
                if (bullet != null) {
                    // Add bullet to bullet array
                    for (int i = 0; i < bullets.length; i++) {
                        if (bullets[i] == null) {
                            bullets[i] = bullet;
                            break;
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Processes collisions between game entities.
     * Detects when bullets hit tanks or walls, and updates game state accordingly.
     */
    private void processCollisions() {
        // Check collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                if (map.getBoundaries().contains(bullets[i].getX(), bullets[i].getY())) {
                    // Bullet is within map boundaries
                    continue;
                } else {
                    // Bullet has gone out of bounds, remove it
                    bullets[i] = null;
                }
            }
        }
    }
}