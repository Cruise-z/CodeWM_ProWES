/**
 * Game class orchestrates the main game loop and manages game state.
 * This class coordinates all game entities and systems.
 */
public class Game {
    // Game entities and systems
    private final Tank player;
    private final Tank[] enemies;
    private Bullet[] bullets;
    private final Map map;
    private final CollisionDetector collisionDetector;
    private final ScoreBoard scoreBoard;

    /**
     * Default constructor for the Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 100); // x, y, health
        this.enemies = new Tank[]{
            new Tank(500, 100, 100),
            new Tank(500, 500, 100)
        };
        this.bullets = new Bullet[0]; // Empty array initially
        this.map = new Map(); // Default map
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * handling input, detecting collisions, and rendering the game.
     */
    public void run() {
        // Simulate a simple game loop
        // In a real implementation, this would contain a proper game loop
        // with timing, input handling, and rendering
        
        // Example of basic game flow:
        // 1. Update player position
        player.move();
        
        // 2. Player fires bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // 3. Update enemy positions
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // 4. Update bullet positions
        updateBullets();
        
        // 5. Detect collisions
        collisionDetector.detectCollisions(this);
        
        // 6. Update score
        scoreBoard.updateScore();
    }

    /**
     * Adds a bullet to the game's bullet collection.
     * 
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        // Create a new array with increased size
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        // Add new bullet
        newBullets[bullets.length] = bullet;
        // Replace reference
        bullets = newBullets;
    }

    /**
     * Updates the position of all bullets in the game.
     */
    private void updateBullets() {
        // Move each bullet
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Remove bullets that have gone off-screen or hit something
        // This is a simplified version - in practice, you'd check for
        // boundary conditions and collisions
        Bullet[] activeBullets = new Bullet[bullets.length];
        int activeCount = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null && !isOffScreen(bullet)) {
                activeBullets[activeCount++] = bullet;
            }
        }
        
        // Trim array to actual active bullets
        if (activeCount < activeBullets.length) {
            Bullet[] trimmedBullets = new Bullet[activeCount];
            System.arraycopy(activeBullets, 0, trimmedBullets, 0, activeCount);
            bullets = trimmedBullets;
        }
    }

    /**
     * Checks if a bullet has moved off the visible screen area.
     * 
     * @param bullet The bullet to check
     * @return true if the bullet is off screen, false otherwise
     */
    private boolean isOffScreen(Bullet bullet) {
        // Simplified check - in a real game you'd check against map boundaries
        return bullet.getX() < 0 || bullet.getY() < 0 || 
               bullet.getX() > 1000 || bullet.getY() > 1000;
    }

    // Getters for game entities (used by collision detector and other systems)
    public Tank getPlayer() {
        return player;
    }

    public Tank[] getEnemies() {
        return enemies;
    }

    public Bullet[] getBullets() {
        return bullets;
    }

    public Map getMap() {
        return map;
    }

    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}