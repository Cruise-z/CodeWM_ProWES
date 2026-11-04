/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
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
     * Starts the game by initializing and running the game loop.
     * This method sets up the initial game state and begins gameplay.
     */
    public void start() {
        // Initialize game state
        initializeGame();
        
        // Main game loop
        while (!isGameOver()) {
            update();
        }
    }

    /**
     * Updates the game state for each frame.
     * This includes updating positions of game objects and checking for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        ball.bounce();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
    }

    /**
     * Checks if the game is over.
     * The game is considered over when all bricks are destroyed or the ball falls below the paddle.
     *
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // Check if all bricks are destroyed
        boolean allDestroyed = true;
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) {
                allDestroyed = false;
                break;
            }
        }
        
        // Check if ball is below paddle
        boolean ballBelowPaddle = ball.getY() > 500; // Assuming 500 is the bottom boundary
        
        return allDestroyed || ballBelowPaddle;
    }

    /**
     * Initializes the game state.
     * Sets up initial positions for game objects.
     */
    private void initializeGame() {
        // Reset ball position
        ball.resetPosition();
        
        // Reset paddle position
        paddle.resetPosition();
    }

    /**
     * Checks for collisions between the ball and bricks.
     * Destroys bricks that are hit by the ball.
     */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (!brick.isDestroyed() && ball.collidesWith(brick)) {
                brick.destroy();
                ball.bounce();
                break; // Only handle one collision per frame
            }
        }
    }

    /**
     * Checks for collision between the ball and the paddle.
     * Makes the ball bounce off the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.collidesWith(paddle)) {
            ball.bounce();
        }
    }
}