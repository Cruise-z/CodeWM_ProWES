/**
 * Game class orchestrates the main game loop and manages game state.
 * This class coordinates all game entities and systems.
 */
public class Game {
    // Game entities and systems
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    /**
     * Default constructor initializes game components.
     */
    public Game() {
        // Initialize game components
        this.map = new Map();
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Empty array initially
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs the game.
     * This method controls the flow of the game by updating game state,
     * handling input, detecting collisions, and rendering.
     */
    public void run() {
        // Game loop
        while (true) {
            // Update player tank
            player.move();
            
            // Update enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Update bullets
            updateBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore();
            
            // Simple delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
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
        
        // Remove bullets that are out of bounds or have hit something
        // This is a simplified implementation - in a real game you'd have more sophisticated
        // bullet management
        Bullet[] newBullets = new Bullet[bullets.length];
        int index = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null && !isOutOfBounds(bullet)) {
                newBullets[index++] = bullet;
            }
        }
        
        // Shrink array if needed
        if (index < newBullets.length) {
            Bullet[] trimmedBullets = new Bullet[index];
            System.arraycopy(newBullets, 0, trimmedBullets, 0, index);
            bullets = trimmedBullets;
        } else {
            bullets = newBullets;
        }
    }

    /**
     * Checks if a bullet is out of bounds of the map.
     * 
     * @param bullet The bullet to check
     * @return true if the bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is outside the boundaries
        return !boundaries.contains(bullet.getX(), bullet.getY());
    }

    // Getters for game components (needed for collision detection)
    public Tank getPlayer() {
        return player;
    }

    public Tank[] getEnemies() {
        return enemies;
    }

    public Bullet[] getBullets() {
        return bullets;
    }

    public void setBullets(Bullet[] bullets) {
        this.bullets = bullets;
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