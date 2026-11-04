/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game.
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
     * Constructor for the Game class.
     * Initializes all game components including player tank, enemy tanks,
     * bullets array, map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position for player
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemy tanks
        initializeEnemies();
    }

    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Simple initialization - in a real game these would be placed
            // at random positions away from the player
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }

    /**
     * Main game loop that runs the game.
     * This method controls the flow of the game by updating game state,
     * handling input, checking collisions, and rendering (in a more complex implementation).
     */
    public void run() {
        // Game loop - simplified for this implementation
        // In a real game, this would run continuously until game over
        
        // Move player tank
        player.move();
        
        // Move enemy tanks (simple AI - move towards player)
        moveEnemiesTowardsPlayer();
        
        // Fire bullets (player and enemies)
        fireBullets();
        
        // Move all bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Moves enemy tanks towards the player's position.
     * This provides basic AI behavior for enemy tanks.
     */
    private void moveEnemiesTowardsPlayer() {
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move(); // Simple move - would include AI logic in a full implementation
            }
        }
    }

    /**
     * Handles firing of bullets by both player and enemies.
     * This method creates new bullets and adds them to the bullets array.
     */
    private void fireBullets() {
        // Player fires
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Enemies fire (simplified - each enemy fires once)
        for (Tank enemy : enemies) {
            if (enemy != null) {
                Bullet enemyBullet = enemy.fire();
                if (enemyBullet != null) {
                    addBullet(enemyBullet);
                }
            }
        }
    }

    /**
     * Adds a bullet to the bullets array.
     * This method finds the first available slot and places the bullet there.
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
     * Moves all active bullets in the game.
     * This updates the position of each bullet in the bullets array.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }

    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets, tanks, and map boundaries.
     */
    private void detectCollisions() {
        collisionDetector.detectCollisions(bullets, enemies, player, map);
    }
}