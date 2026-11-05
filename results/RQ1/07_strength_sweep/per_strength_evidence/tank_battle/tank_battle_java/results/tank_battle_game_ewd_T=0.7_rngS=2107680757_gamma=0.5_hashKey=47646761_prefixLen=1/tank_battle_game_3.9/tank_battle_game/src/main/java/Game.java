/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class is responsible for initializing game components and controlling
 * the overall game flow.
 */
public class Game {
    
    // Game entities
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    
    // Game systems
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;
    
    // Game state
    private boolean gameRunning;
    
    /**
     * Constructor for the Game class.
     * Initializes all game components and entities.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Start with empty bullet array
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.gameRunning = true;
    }
    
    /**
     * Main game loop.
     * Runs until the game is no longer running.
     */
    public void run() {
        while (gameRunning) {
            // Update game state
            update();
            
            // Render game (in a real implementation, this would draw to screen)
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
     * Updates the game state.
     * Handles player input, moves entities, detects collisions, and updates score.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemies
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        detectCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Moves all bullets in the game.
     */
    private void moveBullets() {
        // Create a new array to hold active bullets
        Bullet[] activeBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            // Move the bullet
            bullet.move();
            
            // Check if bullet is still within map boundaries
            if (isWithinBounds(bullet)) {
                // Add to active bullets array
                Bullet[] temp = new Bullet[activeBullets.length + 1];
                System.arraycopy(activeBullets, 0, temp, 0, activeBullets.length);
                temp[activeBullets.length] = bullet;
                activeBullets = temp;
            }
        }
        
        // Update bullets array with active bullets
        bullets = activeBullets;
    }
    
    /**
     * Checks if a bullet is within map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        // Get map boundaries
        int mapWidth = map.getBoundaries().width;
        int mapHeight = map.getBoundaries().height;
        
        // Check if bullet position is within map
        return bullet.getX() >= 0 && bullet.getX() < mapWidth &&
               bullet.getY() >= 0 && bullet.getY() < mapHeight;
    }
    
    /**
     * Detects collisions between game entities.
     */
    private void detectCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            collisionDetector.checkBoundaryCollision(tank, map.getBoundaries());
        }
        collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would draw to screen.
     */
    private void render() {
        // In a real implementation, this would render the game to screen
        // For now, we'll just print some debug info
        System.out.println("Rendering game state...");
        System.out.println("Player at: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Number of bullets: " + bullets.length);
        System.out.println("Enemy positions:");
        for (int i = 0; i < enemies.length; i++) {
            System.out.println("  Enemy " + i + ": (" + enemies[i].getX() + ", " + enemies[i].getY() + ")");
        }
    }
}