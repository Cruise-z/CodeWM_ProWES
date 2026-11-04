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
            // Place enemies randomly within map boundaries
            int x = (int) (Math.random() * (map.getBoundaries().width - 50));
            int y = (int) (Math.random() * (map.getBoundaries().height - 50));
            this.enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that runs the simulation.
     * Continuously updates game state, handles input, detects collisions,
     * and renders the game until the game ends.
     */
    public void run() {
        // Game loop
        while (true) {
            // Update player tank
            player.move();
            
            // Player can fire bullets (simplified for this example)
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
            collisionDetector.detectCollisions(this);

            // Update score
            scoreBoard.updateScore();

            // Simple delay to control game speed (in a real game, this would be handled by a proper game loop)
            try {
                Thread.sleep(100);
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
     * Updates all active bullets in the game.
     * Removes bullets that go off-screen or hit something.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Move the bullet
                bullets[i].move();
                
                // Remove bullet if it goes off screen
                if (!isOnScreen(bullets[i])) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Checks if a bullet is currently on screen.
     * 
     * @param bullet The bullet to check
     * @return true if the bullet is on screen, false otherwise
     */
    private boolean isOnScreen(Bullet bullet) {
        // Simplified check - in a real game, this would check against actual screen dimensions
        return bullet.getX() >= 0 && bullet.getY() >= 0 && 
               bullet.getX() <= map.getBoundaries().width && 
               bullet.getY() <= map.getBoundaries().height;
    }

    // Getters for game entities (used by CollisionDetector and other classes)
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