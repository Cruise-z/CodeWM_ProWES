/**
 * Game class that manages the overall game state and logic.
 * This class coordinates the paddle, ball, and bricks during gameplay.
 */
public class Game {
    
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of bricks per row. */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial x position of the ball. */
    private static final int BALL_START_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball. */
    private static final int BALL_START_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball. */
    private static final int BALL_INITIAL_DX = 3;
    
    /** Initial y velocity of the ball. */
    private static final int BALL_INITIAL_DY = -3;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 15;
    
    /** Initial x position of the paddle. */
    private static final int PADDLE_START_X = (WINDOW_WIDTH - PADDLE_WIDTH) / 2;
    
    /** Initial y position of the paddle. */
    private static final int PADDLE_START_Y = WINDOW_HEIGHT - 50;
    
    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize paddle
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, 
                                PADDLE_WIDTH, PADDLE_HEIGHT);
        
        // Initialize ball
        this.ball = new Ball(BALL_START_X, BALL_START_Y, 
                            BALL_RADIUS, BALL_INITIAL_DX, BALL_INITIAL_DY);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int i = 0; i < bricks.length; i++) {
            if (i > 0 && i % BRICKS_PER_ROW == 0) {
                brickX = BRICK_SPACING;
                brickY += BRICK_HEIGHT + BRICK_SPACING;
            }
            
            this.bricks[i] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            brickX += BRICK_WIDTH + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating the positions of the paddle, ball,
     * checking for collisions, and destroying bricks when hit.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check for ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check for ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                bricks[i] = null;
                break;
            }
        }
        
        // Check if ball is below the paddle (game over condition)
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position
            ball.resetPosition();
        }
    }
}