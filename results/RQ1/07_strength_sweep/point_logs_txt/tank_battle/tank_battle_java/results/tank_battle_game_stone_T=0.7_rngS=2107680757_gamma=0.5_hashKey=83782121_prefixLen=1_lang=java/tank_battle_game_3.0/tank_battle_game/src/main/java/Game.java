/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score tracking throughout the game lifecycle.
 */
public class Game {
    // Game entities
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    // Game constants
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.map = new Map();
        this.player = new Tank(100, 100); // Start player at position (100, 100)
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Place enemies at random positions within map boundaries
            int x = (int) (Math.random() * (map.getBoundaries().width - 50));
            int y = (int) (Math.random() * (map.getBoundaries().height - 50));
            this.enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Executes one iteration of the game cycle including:
     * - Player input handling
     * - Movement updates
     * - Collision detection
     * - Score updates
     * - Rendering (if applicable)
     */
    public void run() {
        // Game loop - runs until game ends
        while (true) {
            // Update player tank
            player.move();
            
            // Player can fire bullets (simplified logic)
            if (Math.random() > 0.95) { // 5% chance per frame to fire
                Bullet bullet = player.fire();
                if (bullet != null) {
                    addBullet(bullet);
                }
            }

            // Update enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                    
                    // Enemies have a chance to fire
                    if (Math.random() > 0.98) { // 2% chance per frame to fire
                        Bullet bullet = enemy.fire();
                        if (bullet != null) {
                            addBullet(bullet);
                        }
                    }
                }
            }

            // Update all bullets
            updateBullets();

            // Detect collisions
            collisionDetector.detectCollisions(bullets, enemies, player, map);

            // Update score based on game events
            scoreBoard.updateScore();

            // Simple delay to control game speed
            try {
                Thread.sleep(100); // Sleep for 100ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Adds a bullet to the active bullets array.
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
     * Updates the position of all active bullets.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
                
                // Remove bullets that go off-screen or hit something
                if (isOffScreen(bullets[i]) || isHit(bullets[i])) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Checks if a bullet has moved off the screen.
     * 
     * @param bullet The bullet to check
     * @return true if the bullet is off screen, false otherwise
     */
    private boolean isOffScreen(Bullet bullet) {
        // Simplified off-screen check
        return bullet.getX() < 0 || bullet.getY() < 0 ||
               bullet.getX() > map.getBoundaries().width ||
               bullet.getY() > map.getBoundaries().height;
    }

    /**
     * Checks if a bullet has hit a target.
     * 
     * @param bullet The bullet to check
     * @return true if the bullet has hit a target, false otherwise
     */
    private boolean isHit(Bullet bullet) {
        // Simplified hit detection logic
        // In a real game, this would check against all tanks/boundaries
        return false;
    }
}