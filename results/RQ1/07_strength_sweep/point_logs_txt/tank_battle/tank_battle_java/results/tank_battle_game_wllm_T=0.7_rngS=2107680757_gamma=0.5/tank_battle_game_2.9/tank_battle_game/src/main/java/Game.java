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
        Bullet[] validBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            // Move the bullet
            bullet.move();
            
            // Check if bullet is still within map boundaries
            if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                // Add to valid bullets array
                Bullet[] temp = new Bullet[validBullets.length + 1];
                System.arraycopy(validBullets, 0, temp, 0, validBullets.length);
                temp[validBullets.length] = bullet;
                validBullets = temp;
            }
        }
        
        // Replace bullets array with valid ones
        bullets = validBullets;
    }
    
    /**
     * Handles player firing actions.
     * Creates a new bullet when the player fires.
     */
    private void handlePlayerFiring() {
        // Player fires (simplified for now)
        Bullet newBullet = player.fire();
        if (newBullet != null) {
            // Add new bullet to the array
            Bullet[] temp = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, temp, 0, bullets.length);
            temp[bullets.length] = newBullet;
            bullets = temp;
        }
    }
    
    /**
     * Checks for collisions between game entities.
     * Detects collisions between bullets and tanks, updating scores accordingly.
     */
    private void checkCollisions() {
        // Get all collisions
        boolean[][] collisions = collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Process collisions
        for (int i = 0; i < collisions.length; i++) {
            for (int j = 0; j < collisions[i].length; j++) {
                if (collisions[i][j]) {
                    // Update score when a collision occurs
                    scoreBoard.updateScore();
                }
            }
        }
    }
}