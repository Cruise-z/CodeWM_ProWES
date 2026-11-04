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
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial positions and starts the main game execution.
     */
    public void start() {
        // Initialize game objects
        paddle.setPosition(400, 550); // Example initial position
        ball.setPosition(400, 300);   // Example initial position
        ball.setVelocity(2, -2);      // Example initial velocity
        
        // Initialize bricks in a grid pattern
        int brickWidth = 75;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        int padding = 10;
        
        for (int i = 0; i < bricks.length; i++) {
            int x = startX + (i % 5) * (brickWidth + padding);
            int y = startY + (i / 5) * (brickHeight + padding);
            bricks[i].setPosition(x, y);
        }
        
        // Start the game loop
        update();
    }

    /**
     * Updates the game state.
     * This method handles the core game logic including:
     * - Moving the paddle
     * - Moving the ball
     * - Handling ball collisions
     * - Checking for brick destruction
     * - Updating the game display
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing off walls
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Handle ball bouncing off the paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check for brick collisions
        for (Brick brick : bricks) {
            if (brick.isVisible() && ball.intersects(brick)) {
                brick.destroy();
                ball.bounceY();
                break; // Only one brick can be hit per frame
            }
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.getY() > 600) {
            // Reset ball position or end game
            ball.setPosition(400, 300);
            ball.setVelocity(2, -2);
        }
    }
}