/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class coordinates the movement of tanks, bullets, and handles collisions
 * and scoring.
 */
public class Game {
    // Game entities
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    // Game state
    private boolean gameRunning;

    /**
     * Constructor initializes all game components.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Start with no bullets
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameRunning = true;
    }

    /**
     * Main game loop that runs until the game ends.
     */
    public void run() {
        // Game loop
        while (gameRunning) {
            // Process player input (simplified for this example)
            processInput();

            // Update game state
            update();

            // Render game (simplified for this example)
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
     * Process player input and update game state.
     */
    private void processInput() {
        // In a real implementation, this would handle keyboard input
        // For now, we'll simulate some actions
        
        // Move player tank
        player.move();
        
        // Fire bullet (simplified)
        if (Math.random() > 0.9) { // 10% chance to fire each frame
            Bullet bullet = player.fire();
            if (bullet != null) {
                addBullet(bullet);
            }
        }
        
        // Move enemies
        for (Tank enemy : enemies) {
            enemy.move();
        }
    }

    /**
     * Update game state including positions and collision detection.
     */
    private void update() {
        // Move all bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Move all bullets in the game.
     */
    private void moveBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }

    /**
     * Detect collisions between bullets, tanks, and map boundaries.
     */
    private void detectCollisions() {
        // Check collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Check collisions with map boundaries
        collisionDetector.checkMapBoundaries(bullets, map);
    }

    /**
     * Add a new bullet to the game.
     *
     * @param bullet the bullet to add
     */
    private void addBullet(Bullet bullet) {
        // Create new array with increased size
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Replace reference
        bullets = newBullets;
    }

    /**
     * Render the current game state (simplified).
     */
    private void render() {
        // In a real implementation, this would draw the game to screen
        // For now, we just print a simple status
        System.out.println("Game running... Player at (" + player.getX() + ", " + player.getY() + ")");
    }
}