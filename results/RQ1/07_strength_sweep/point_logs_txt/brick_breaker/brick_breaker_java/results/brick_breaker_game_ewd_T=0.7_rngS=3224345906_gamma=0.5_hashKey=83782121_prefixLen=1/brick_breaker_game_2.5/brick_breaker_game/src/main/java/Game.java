/**
 * Game class that manages the game state and logic.
 * This class contains the main game loop and coordinates all game elements.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Flag to indicate if the game is running. */
    private boolean isRunning;
    
    /** Default constructor for the Game class. */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[10]; // Initialize with 10 bricks
        
        // Initialize bricks with default positions
        for (int i = 0; i < bricks.length; i++) {
            bricks[i] = new Brick(i * 60 + 30, 50); // Position bricks in a row
        }
        
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and starting the main loop.
     */
    public void start() {
        isRunning = true;
        System.out.println("Game started!");
        
        // Main game loop
        while (isRunning) {
            update();
            
            try {
                // Add a small delay to control game speed
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state.
     * This method updates the position of the ball and paddle,
     * checks for collisions, and handles brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions with walls
        ball.bounce();
        
        // Check for ball collisions with bricks
        checkBrickCollisions();
        
        // Check for ball collisions with paddle
        checkPaddleCollision();
        
        // Check if ball is out of bounds
        if (ball.getY() > 400) {
            isRunning = false;
            System.out.println("Game Over!");
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i].isVisible()) {
                // Simple collision detection (assuming rectangular shapes)
                if (ball.getX() > bricks[i].getX() && 
                    ball.getX() < bricks[i].getX() + 50 &&
                    ball.getY() > bricks[i].getY() && 
                    ball.getY() < bricks[i].getY() + 20) {
                    
                    bricks[i].destroy();
                    ball.bounce(); // Bounce the ball when hitting a brick
                    
                    // Check if all bricks are destroyed
                    boolean allDestroyed = true;
                    for (Brick brick : bricks) {
                        if (brick.isVisible()) {
                            allDestroyed = false;
                            break;
                        }
                    }
                    
                    if (allDestroyed) {
                        isRunning = false;
                        System.out.println("You Win!");
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        // Simple collision detection with paddle
        if (ball.getY() > 350 && 
            ball.getY() < 370 &&
            ball.getX() > paddle.getX() && 
            ball.getX() < paddle.getX() + 100) {
            
            ball.bounce(); // Bounce the ball off the paddle
        }
    }
}