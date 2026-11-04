/**
 * Game class manages the core game logic, state transitions, and
 * interactions between game entities like Paddle, Ball, and Bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks to be broken by the ball. */
    private Brick[] bricks;
    
    /** Flag indicating if the game is currently running. */
    private boolean isRunning;
    
    /** Number of bricks remaining in the game. */
    private int bricksRemaining;

    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[10]; // Initialize with 10 bricks
        this.isRunning = false;
        this.bricksRemaining = 0;
        
        // Initialize bricks with default positions and statuses
        for (int i = 0; i < this.bricks.length; i++) {
            this.bricks[i] = new Brick();
        }
        this.bricksRemaining = this.bricks.length;
    }

    /**
     * Starts the game loop.
     */
    public void start() {
        this.isRunning = true;
        // In a real implementation, this would start a game loop
        // For now, we just set the flag to indicate the game has started
    }

    /**
     * Updates the game state.
     * This method should be called regularly to update the game simulation.
     */
    public void update() {
        if (!this.isRunning) {
            return;
        }
        
        // Update paddle position (assumes some input mechanism)
        this.paddle.move();
        
        // Update ball position and handle collisions
        this.ball.move();
        this.handleCollisions();
        
        // Check if all bricks are destroyed
        if (this.bricksRemaining <= 0) {
            this.isRunning = false;
        }
    }
    
    /**
     * Handles collision detection between ball and other game objects.
     */
    private void handleCollisions() {
        // Check collision with bricks
        for (Brick brick : this.bricks) {
            if (!brick.isDestroyed() && this.ball.collidesWith(brick)) {
                brick.destroy();
                this.ball.bounce();
                this.bricksRemaining--;
            }
        }
        
        // Check collision with walls
        if (this.ball.getX() <= 0 || this.ball.getX() >= 800) {
            this.ball.bounce();
        }
        if (this.ball.getY() <= 0) {
            this.ball.bounce();
        }
        
        // Check collision with paddle
        if (this.ball.collidesWith(this.paddle)) {
            this.ball.bounce();
        }
    }
}