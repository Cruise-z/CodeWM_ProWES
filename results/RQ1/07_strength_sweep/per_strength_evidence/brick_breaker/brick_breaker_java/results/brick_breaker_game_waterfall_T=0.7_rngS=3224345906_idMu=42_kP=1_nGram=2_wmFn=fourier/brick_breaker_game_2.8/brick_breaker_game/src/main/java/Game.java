/**
 * Game class that manages the game state and logic.
 * This class contains the main game loop and coordinates
 * the behavior of the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that can be destroyed by the ball. */
    private Brick[] bricks;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 2.0;
    
    /** Constructor initializes the game components. */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, 
                                                          BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game by initializing the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate the logic
        update();
    }
    
    /**
     * Updates the game state.
     * This method should be called repeatedly to update the game.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing off walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounce(true); // horizontal bounce
        }
        if (ball.getY() <= 0) {
            ball.bounce(false); // vertical bounce
        }
        
        // Handle ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce(false); // vertical bounce
        }
        
        // Handle ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounce(false); // vertical bounce
                break;
            }
        }
        
        // Check if ball fell below the paddle
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position
            ball.reset(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        }
    }
}