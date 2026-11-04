/**
 * Game class that manages the game state and logic.
 * This class coordinates the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;

    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[10]; // Initialize array with 10 bricks
        
        // Initialize each brick
        for (int i = 0; i < bricks.length; i++) {
            bricks[i] = new Brick();
        }
    }

    /**
     * Starts the game by initializing the game state and beginning the update loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }

    /**
     * Updates the game state.
     * This method would typically be called repeatedly in a game loop.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for collisions and handle them
        checkCollisions();
    }
    
    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkCollisions() {
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce();
        }
        
        // Check collision with bricks
        for (Brick brick : bricks) {
            if (brick.isVisible() && ball.intersects(brick)) {
                brick.destroy();
                ball.bounce();
                break; // Only handle first collision per frame
            }
        }
    }
}