/**
 * Game class manages the overall game state and logic.
 * It coordinates between paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Number of bricks in the array. */
    private static final int BRICK_COUNT = 10;
    
    /** Default constructor initializes game components. */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[BRICK_COUNT];
        
        // Initialize bricks
        for (int i = 0; i < BRICK_COUNT; i++) {
            this.bricks[i] = new Brick();
        }
    }
    
    /**
     * Starts the game by initializing game components and entering the main loop.
     */
    public void start() {
        // In a real implementation, this would start the main game loop
        // For now, we'll just call update once to demonstrate the flow
        update();
    }
    
    /**
     * Updates the game state by moving objects and checking for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball bouncing
        ball.bounce();
        
        // Check for brick destruction
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null) {
                bricks[i].destroy();
            }
        }
    }
}