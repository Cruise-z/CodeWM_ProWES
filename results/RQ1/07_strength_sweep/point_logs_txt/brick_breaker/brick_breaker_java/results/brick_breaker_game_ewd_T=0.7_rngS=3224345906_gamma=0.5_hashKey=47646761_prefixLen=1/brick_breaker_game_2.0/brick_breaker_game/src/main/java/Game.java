/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, updates game objects, and handles game flow.
 */
public class Game {
    /** The paddle object in the game */
    private Paddle paddle;
    
    /** The ball object in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of bricks per row */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        initializeBricks();
        paddle = new Paddle(WINDOW_WIDTH / 2.0, WINDOW_HEIGHT - 50);
        ball = new Ball(WINDOW_WIDTH / 2.0, WINDOW_HEIGHT / 2.0, INITIAL_BALL_SPEED);
    }
    
    /** Initialize the bricks array with positioned bricks */
    private void initializeBricks() {
        bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICKS_PER_ROW; j++) {
                bricks[i * BRICKS_PER_ROW + j] = new Brick(
                    brickX + j * (BRICK_WIDTH + BRICK_SPACING),
                    brickY + i * (BRICK_HEIGHT + BRICK_SPACING),
                    BRICK_WIDTH,
                    BRICK_HEIGHT
                );
            }
        }
    }
    
    /**
     * Starts the game by initializing and running the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just simulate the initial update
        update();
    }
    
    /**
     * Updates the game state including paddle, ball, and brick positions.
     * This method simulates one frame of the game.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing
        handleBallBouncing();
        
        // Check for collisions with bricks
        checkBrickCollisions();
    }
    
    /** Handles ball bouncing off walls and paddle */
    private void handleBallBouncing() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounce(true); // true for horizontal bounce
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounce(false); // false for vertical bounce
        }
        
        // Bounce off paddle
        if (ball.intersects(paddle)) {
            ball.bounce(false); // vertical bounce when hitting paddle
        }
    }
    
    /** Checks for collisions between the ball and bricks */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark brick as destroyed
                ball.bounce(false); // Vertical bounce upon hitting brick
                break; // Only process first collision to avoid multiple bounces
            }
        }
    }
}