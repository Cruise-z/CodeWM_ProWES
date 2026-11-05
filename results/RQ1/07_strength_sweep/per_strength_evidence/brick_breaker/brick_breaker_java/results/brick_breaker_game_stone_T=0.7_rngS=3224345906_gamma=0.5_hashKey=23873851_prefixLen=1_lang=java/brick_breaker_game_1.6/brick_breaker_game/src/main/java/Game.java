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
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }

    /**
     * Updates the game state.
     * This method would typically be called in a game loop.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for collisions and handle bouncing
        ball.bounce();
        
        // Check for brick destruction
        for (Brick brick : bricks) {
            if (brick != null) {
                brick.destroy();
            }
        }
    }
}