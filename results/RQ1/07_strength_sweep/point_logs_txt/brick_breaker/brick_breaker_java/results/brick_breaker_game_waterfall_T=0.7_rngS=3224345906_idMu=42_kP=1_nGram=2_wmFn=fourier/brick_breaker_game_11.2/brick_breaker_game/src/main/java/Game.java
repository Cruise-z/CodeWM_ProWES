/**
 * Game class manages the overall game state and logic.
 * It coordinates between paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that can be destroyed by the ball. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Gap between bricks. */
    private static final int BRICK_GAP = 5;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 2.0;
    
    /** Constructor initializes game components. */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /** Initializes the brick layout. */
    private void initializeBricks() {
        int startX = BRICK_GAP;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int index = row * BRICK_COLS + col;
                bricks[index] = new Brick(
                    startX + col * (BRICK_WIDTH + BRICK_GAP),
                    startY + row * (BRICK_HEIGHT + BRICK_GAP),
                    BRICK_WIDTH,
                    BRICK_HEIGHT
                );
            }
        }
    }
    
    /** Starts the game loop. */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /** Updates the game state. */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball bouncing
        handleBallBouncing();
        
        // Check for brick collisions
        handleBrickCollisions();
    }
    
    /** Handles ball bouncing off walls and paddle. */
    private void handleBallBouncing() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounce("x");
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounce("y");
        }
        
        // Bounce off paddle
        if (ball.intersects(paddle)) {
            ball.bounce("y");
        }
    }
    
    /** Checks for collisions with bricks and handles destruction. */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark as destroyed
                ball.bounce("y");
                break; // Only one collision per frame
            }
        }
    }
}