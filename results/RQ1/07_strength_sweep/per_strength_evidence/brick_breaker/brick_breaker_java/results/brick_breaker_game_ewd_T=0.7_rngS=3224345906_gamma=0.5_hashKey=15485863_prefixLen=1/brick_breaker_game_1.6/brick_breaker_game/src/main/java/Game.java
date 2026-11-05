/**
 * Game class that manages the core game logic and state.
 * This class coordinates the paddle, ball, and bricks during gameplay.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to destroy. */
    private Brick[] bricks;

    /**
     * Default constructor for the Game class.
     * Initializes the game components with default values.
     */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[10]; // Initialize array with 10 bricks
        
        // Initialize each brick in the array
        for (int i = 0; i < bricks.length; i++) {
            bricks[i] = new Brick();
        }
    }

    /**
     * Starts the game by initializing the game state and entering the main loop.
     * This method sets up the initial game conditions and begins the update cycle.
     */
    public void start() {
        // Initialize game state
        initializeGame();
        
        // Enter main game loop
        while (isGameActive()) {
            update();
        }
    }

    /**
     * Updates the game state for one frame.
     * This method handles the core game logic including:
     * - Moving the paddle
     * - Moving the ball
     * - Checking for collisions
     * - Updating brick states
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions
        checkBallCollisions();
        
        // Update brick states
        updateBricks();
    }

    /**
     * Initializes the game state at the beginning of a new game.
     * Sets up initial positions, velocities, and other game parameters.
     */
    private void initializeGame() {
        // Reset paddle position
        paddle.resetPosition();
        
        // Reset ball position and velocity
        ball.resetPosition();
        ball.resetVelocity();
        
        // Reset all bricks
        for (Brick brick : bricks) {
            brick.reset();
        }
    }

    /**
     * Checks for collisions between the ball and other game objects.
     * Handles collision detection with walls, paddle, and bricks.
     */
    private void checkBallCollisions() {
        // Check wall collisions
        if (ball.isHittingLeftWall() || ball.isHittingRightWall()) {
            ball.bounceX();
        }
        
        if (ball.isHittingTopWall()) {
            ball.bounceY();
        }
        
        // Check paddle collision
        if (ball.isHittingPaddle(paddle)) {
            ball.bounceY();
        }
        
        // Check brick collisions
        for (Brick brick : bricks) {
            if (!brick.isDestroyed() && ball.isHittingBrick(brick)) {
                brick.destroy();
                ball.bounceY();
                break; // Only process one collision per frame
            }
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.isOutOfBounds()) {
            resetBall();
        }
    }

    /**
     * Updates the state of all bricks in the game.
     * Currently just checks if any bricks have been destroyed.
     */
    private void updateBricks() {
        // In a more complex implementation, this would handle brick animations or effects
        // For now, we just ensure all bricks are properly updated
        for (Brick brick : bricks) {
            brick.update();
        }
    }

    /**
     * Determines if the game is currently active.
     * This method can be extended to include win/lose conditions.
     *
     * @return true if the game should continue, false otherwise
     */
    private boolean isGameActive() {
        // Simple implementation - game continues until ball goes out of bounds
        // In a real implementation, this would check win/lose conditions
        return !ball.isOutOfBounds();
    }

    /**
     * Resets the ball to its starting position.
     * This is called when the ball goes out of bounds.
     */
    private void resetBall() {
        ball.resetPosition();
        ball.resetVelocity();
    }
}