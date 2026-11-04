/**
 * Game class that manages the core game logic and state transitions.
 * This class coordinates the paddle, ball, and bricks to create the gameplay experience.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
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
        
        // Initialize each brick with default values
        for (int i = 0; i < bricks.length; i++) {
            bricks[i] = new Brick();
        }
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial positions and starts the game mechanics.
     */
    public void start() {
        // Initialize game objects
        paddle.setPosition(400, 550); // Set paddle position
        ball.setPosition(400, 300);   // Set ball position
        ball.setVelocity(2, -2);      // Set initial ball velocity
        
        // Initialize bricks in a grid pattern
        int brickWidth = 75;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        int horizontalSpacing = 10;
        int verticalSpacing = 10;
        
        for (int i = 0; i < bricks.length; i++) {
            int row = i / 5;
            int col = i % 5;
            bricks[i].setPosition(
                startX + col * (brickWidth + horizontalSpacing),
                startY + row * (brickHeight + verticalSpacing)
            );
        }
        
        // Start the game loop
        update();
    }

    /**
     * Updates the game state by moving objects and checking for collisions.
     * This method represents a single frame of the game loop.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check for ball collision with paddle
        if (ball.collidesWith(paddle)) {
            ball.bounceY();
        }
        
        // Check for ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i].isVisible() && ball.collidesWith(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                break;
            }
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.getY() > 600) {
            System.out.println("Game Over!");
        }
    }
}