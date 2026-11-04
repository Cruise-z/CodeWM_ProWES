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
     * Main game loop that controls the flow of the game.
     * Runs until the game is over.
     */
    public void run() {
        // Game loop
        while (!isGameOver()) {
            update();
            render();
        }
    }

    /**
     * Updates the state of all game entities.
     * Handles player input, moves bullets, detects collisions, and updates scores.
     */
    private void update() {
        // Move player tank
        player.move();

        // Move all bullets
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }

        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);

        // Update score based on collisions
        scoreBoard.updateScore();
    }

    /**
     * Renders the current state of the game.
     * In a real implementation, this would draw to a screen or console.
     */
    private void render() {
        // In a real game, this would handle rendering logic
        // For now, we'll just print some debug info
        System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Enemies alive: " + countAliveEnemies());
        System.out.println("Score: " + scoreBoard.getScore());
    }

    /**
     * Checks if the game is over.
     * 
     * @return true if game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player is destroyed or all enemies are destroyed
        return player.getHealth() <= 0 || countAliveEnemies() == 0;
    }

    /**
     * Counts the number of alive enemies.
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
     * Getter for player tank.
     * 
     * @return player tank
     */
    public Tank getPlayer() {
        return player;
    }

    /**
     * Getter for enemies array.
     * 
     * @return enemies array
     */
    public Tank[] getEnemies() {
        return enemies;
    }

    /**
     * Getter for bullets array.
     * 
     * @return bullets array
     */
    public Bullet[] getBullets() {
        return bullets;
    }

    /**
     * Getter for map.
     * 
     * @return map object
     */
    public Map getMap() {
        return map;
    }

    /**
     * Getter for collision detector.
     * 
     * @return collision detector object
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Getter for score board.
     * 
     * @return score board object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}