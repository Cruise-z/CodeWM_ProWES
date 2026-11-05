/**
 * Game class orchestrates the main game loop and manages game entities.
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

    // Constants for game configuration
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor for Game class.
     * Initializes all game components including player tank, enemy tanks,
     * map boundaries, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemy tanks
        initializeEnemies();
    }

    /**
     * Initializes the enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Generate random position within map boundaries
            int x = (int) (Math.random() * (map.getBoundaries().width - 50));
            int y = (int) (Math.random() * (map.getBoundaries().height - 50));
            enemies[i] = new Tank(x, y, 30); // x, y, health
        }
    }

    /**
     * Main game loop that runs until the game ends.
     * This method handles updating game state, processing input,
     * detecting collisions, and rendering the game.
     */
    public void run() {
        // Game loop - continues until game over condition
        while (!isGameOver()) {
            // Process player input (movement and firing)
            processPlayerInput();
            
            // Update all game entities
            updateEntities();
            
            // Detect and handle collisions
            handleCollisions();
            
            // Update score based on game events
            updateScore();
            
            // Render game state (in a real implementation, this would draw to screen)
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
     * Processes player input for movement and firing actions.
     */
    private void processPlayerInput() {
        // In a real implementation, this would read from input devices
        // For now, we'll simulate some basic movements
        
        // Move player tank
        player.move();
        
        // Simulate firing bullets periodically
        if (Math.random() > 0.9) { // 10% chance to fire each frame
            Bullet bullet = player.fire();
            if (bullet != null) {
                addBullet(bullet);
            }
        }
    }

    /**
     * Updates the state of all active game entities.
     */
    private void updateEntities() {
        // Update player tank
        player.update();
        
        // Update enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                enemy.update();
            }
        }
        
        // Update bullets
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].update();
            }
        }
    }

    /**
     * Handles collisions between game entities.
     */
    private void handleCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        collisionDetector.checkBoundaryCollisions(enemies, map);
        collisionDetector.checkBoundaryCollisions(new Tank[]{player}, map);
    }

    /**
     * Updates the game score based on current events.
     */
    private void updateScore() {
        // In a real implementation, this would check for kills or other scoring events
        scoreBoard.updateScore();
    }

    /**
     * Renders the current game state.
     * In a real implementation, this would draw to a display.
     */
    private void render() {
        // In a real implementation, this would render the game state
        // For now, just print a simple status message
        System.out.println("Game running... Player health: " + player.getHealth());
    }

    /**
     * Checks if the game is over based on win/lose conditions.
     *
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player dies or all enemies are defeated
        return !player.isAlive() || areAllEnemiesDefeated();
    }

    /**
     * Checks if all enemy tanks have been defeated.
     *
     * @return true if all enemies are defeated, false otherwise
     */
    private boolean areAllEnemiesDefeated() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                return false;
            }
        }
        return true;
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
}