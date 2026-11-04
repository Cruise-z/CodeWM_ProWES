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
    
    // Game systems
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;
    
    // Game state
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 50, 200);
        }
        this.bullets = new Bullet[0]; // Start with no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Runs the main game loop.
     * This method controls the flow of the game including updating game state,
     * handling input, checking collisions, and rendering (simulated).
     */
    public void run() {
        // Mark game as running
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Check for collisions
            checkCollisions();
            
            // Update score
            scoreBoard.updateScore();
            
            // Simulate frame delay (in a real game, this would be replaced with actual rendering)
            try {
                Thread.sleep(100); // Sleep for 100ms to simulate game tick
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by moving entities and handling actions.
     * This method simulates the passage of time in the game.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            enemy.move();
        }
        
        // Move bullets
        moveBullets();
        
        // Handle player firing
        handlePlayerFiring();
    }
    
    /**
     * Moves all existing bullets in the game.
     * Removes bullets that have moved outside the map boundaries.
     */
    private void moveBullets() {
        // Create a new array for bullets that are still within bounds
        Bullet[] activeBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            // Move the bullet
            bullet.move();
            
            // Check if bullet is still within map boundaries
            if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                // Add to active bullets array
                Bullet[] temp = new Bullet[activeBullets.length + 1];
                System.arraycopy(activeBullets, 0, temp, 0, activeBullets.length);
                temp[activeBullets.length] = bullet;
                activeBullets = temp;
            }
        }
        
        // Replace bullets array with active bullets only
        bullets = activeBullets;
    }
    
    /**
     * Handles player firing action.
     * Creates a new bullet when the player fires.
     */
    private void handlePlayerFiring() {
        // Get the current position of the player tank
        int playerX = player.getX();
        int playerY = player.getY();
        
        // Create a new bullet at the player's position
        Bullet newBullet = player.fire();
        
        // Add the new bullet to the bullets array
        Bullet[] temp = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, temp, 0, bullets.length);
        temp[bullets.length] = newBullet;
        bullets = temp;
    }
    
    /**
     * Checks for collisions between game entities.
     * This method uses the collision detector to identify collisions
     * and notifies the score board to update scores accordingly.
     */
    private void checkCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        collisionDetector.checkTankBoundaries(enemies, map);
        collisionDetector.checkTankBoundaries(new Tank[]{player}, map);
    }
}