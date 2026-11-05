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
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    // Game constants
    private static final int MAX_BULLETS = 100;
    private static final int MAX_ENEMIES = 10;

    /**
     * Constructor for the Game class.
     * Initializes all game components including player tank, enemies, map,
     * collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200, 30);
        }
    }

    /**
     * Main game loop.
     * Runs the game until termination condition is met.
     */
    public void run() {
        // Game loop
        while (true) {
            // Update game state
            updateGameState();
            
            // Check for game over conditions
            if (isGameOver()) {
                break;
            }
            
            // Small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Display final score
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Updates the state of all game entities.
     * Handles tank movements, bullet movements, and collision detection.
     */
    private void updateGameState() {
        // Move player tank
        player.move();
        
        // Move enemies
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                enemy.move();
            }
        }
        
        // Fire bullets (simplified logic)
        fireBullets();
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Handles bullet firing logic.
     * Player fires a bullet and enemies may fire randomly.
     */
    private void fireBullets() {
        // Player fires
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Enemies fire randomly
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0 && Math.random() > 0.95) {
                Bullet enemyBullet = enemy.fire();
                if (enemyBullet != null) {
                    addBullet(enemyBullet);
                }
            }
        }
    }

    /**
     * Adds a bullet to the bullets array.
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
                
                // Remove bullet if it goes out of bounds
                if (!map.getBoundaries().contains(bullets[i].getX(), bullets[i].getY())) {
                    bullets[i] = null;
                }
            }
        }
    }

    /**
     * Detects collisions between bullets and tanks.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player tank
                if (player.getHealth() > 0 && collisionDetector.isColliding(bullets[i], player)) {
                    player.takeDamage(10);
                    bullets[i] = null; // Remove bullet
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && enemies[j].getHealth() > 0 && 
                        collisionDetector.isColliding(bullets[i], enemies[j])) {
                        enemies[j].takeDamage(20);
                        bullets[i] = null; // Remove bullet
                        
                        // Update score when enemy is hit
                        if (enemies[j].getHealth() <= 0) {
                            scoreBoard.addPoints(100);
                        }
                        break;
                    }
                }
            }
        }
    }

    /**
     * Checks if the game is over.
     * 
     * @return true if game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends if player tank is destroyed
        if (player.getHealth() <= 0) {
            return true;
        }
        
        // Game ends if all enemies are destroyed
        boolean allEnemiesDestroyed = true;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                allEnemiesDestroyed = false;
                break;
            }
        }
        
        return allEnemiesDestroyed;
    }
}