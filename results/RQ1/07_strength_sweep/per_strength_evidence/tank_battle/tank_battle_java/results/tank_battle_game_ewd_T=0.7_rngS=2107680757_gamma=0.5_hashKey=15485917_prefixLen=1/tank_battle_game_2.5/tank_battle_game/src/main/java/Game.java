/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class coordinates the movement of tanks, bullets, and handles collisions and scoring.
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
     * map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200, 30);
        }
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop.
     * Runs the game until it's explicitly stopped.
     */
    public void run() {
        // Simulate game loop with a simple iteration
        for (int i = 0; i < 10; i++) {
            update();
            render();
        }
    }

    /**
     * Updates the state of all game entities.
     * Handles tank movements, bullet movements, and collision detection.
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

        // Fire bullets
        fireBullets();

        // Move bullets
        moveBullets();

        // Detect collisions
        collisionDetector.detectCollisions(this);

        // Update score
        scoreBoard.updateScore(this);
    }

    /**
     * Handles player and enemy tank firing actions.
     */
    private void fireBullets() {
        // Player fires
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }

        // Enemies fire (simple implementation)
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
     * Adds a bullet to the bullets array if space is available.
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
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }

    /**
     * Renders the current state of the game.
     * In a real implementation, this would handle drawing to a screen.
     */
    private void render() {
        // In a real game, this would render the current state
        System.out.println("Rendering game state...");
        System.out.println("Player at: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Enemies alive: " + countAliveEnemies());
        System.out.println("Bullets fired: " + countActiveBullets());
    }

    /**
     * Counts the number of alive enemy tanks.
     *
     * @return number of alive enemies
     */
    private int countAliveEnemies() {
        int count = 0;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of active bullets.
     *
     * @return number of active bullets
     */
    private int countActiveBullets() {
        int count = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                count++;
            }
        }
        return count;
    }

    // Getters for game entities (used by other components)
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