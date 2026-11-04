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
            
            // Small delay to control game speed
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
     * This method handles movement, shooting, and collision detection.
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
        
        // Handle player firing
        handlePlayerFiring();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Moves all active bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that are off-screen or have traveled too far
                if (!isWithinBounds(bullets[i]) || bullets[i].getDistanceTraveled() > 500) {
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Handles player tank firing actions.
     */
    private void handlePlayerFiring() {
        // Simple firing mechanism - in a real game this would be triggered by input
        Bullet bullet = player.fire();
        if (bullet != null) {
            addBullet(bullet);
        }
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
     * Checks if a bullet is within the game boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        int x = bullet.getX();
        int y = bullet.getY();
        var boundaries = map.getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Detects collisions between game entities.
     */
    private void detectCollisions() {
        collisionDetector.detectCollisions(player, enemies, bullets, map);
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real implementation, this would draw the game state
        // For now, we just print a simple message
        System.out.println("Rendering game...");
    }
}