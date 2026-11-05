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
     * Initializes the game components.
     * Sets up the paddle, ball, and bricks with default positions.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle();
        
        // Initialize the ball
        this.ball = new Ball();
        
        // Initialize bricks array
        this.bricks = new Brick[10];
        
        // Create and position bricks
        for (int i = 0; i < this.bricks.length; i++) {
            this.bricks[i] = new Brick(i * 60 + 30, 50);
        }
    }

    /**
     * Starts the game loop.
     * This method would typically contain the main game loop,
     * but for this implementation we'll just call update once.
     */
    public void start() {
        update();
    }

    /**
     * Updates the game state.
     * This includes moving the paddle, ball, and checking for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        ball.bounce();
        
        // Check for ball collision with bricks
        for (Brick brick : bricks) {
            if (brick != null && ball.collidesWith(brick)) {
                brick.destroy();
            }
        }
    }
}