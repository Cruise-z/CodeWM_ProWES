/**
 * Game class represents the main game logic for Brick Breaker.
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
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = (WINDOW_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /** Initial x position of the paddle */
    private static final int PADDLE_X = (WINDOW_WIDTH - 100) / 2;
    
    /** Initial y position of the paddle */
    private static final int PADDLE_Y = WINDOW_HEIGHT - 50;
    
    /** Initial x position of the ball */
    private static final int BALL_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball */
    private static final int BALL_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball */
    private static final int BALL_DX = 3;
    
    /** Initial y velocity of the ball */
    private static final int BALL_DY = -3;
    
    /**
     * Constructor for the Game class.
     * Initializes game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(PADDLE_X, PADDLE_Y);
        
        // Initialize the ball
        this.ball = new Ball(BALL_X, BALL_Y, BALL_DX, BALL_DY);
        
        // Initialize bricks array
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Create bricks
        createBricks();
    }
    
    /**
     * Creates and positions the bricks in the game.
     */
    private void createBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we just initialize everything
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating paddle, ball, and checking collisions.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check ball collisions
        checkBallCollisions();
        
        // Check if ball is out of bounds
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position when it goes below the screen
            ball.reset(BALL_X, BALL_Y, BALL_DX, BALL_DY);
        }
    }
    
    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkBallCollisions() {
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
        
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getWidth()) {
            ball.bounceX();
        }
        
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
    }
}