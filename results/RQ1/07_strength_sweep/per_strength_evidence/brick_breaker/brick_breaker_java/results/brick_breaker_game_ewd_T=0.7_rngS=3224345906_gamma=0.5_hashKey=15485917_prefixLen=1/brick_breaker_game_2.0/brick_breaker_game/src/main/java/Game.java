/**
 * Game class manages the core game logic, state transitions, and result computation.
 * It coordinates between the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = (WINDOW_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 30);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            int brickX = BRICK_SPACING;
            
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain a loop that updates the game state
     * and renders the graphics.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just simulate the initial setup
        
        // Update the game state once to set up initial positions
        update();
    }
    
    /**
     * Updates the game state including paddle position, ball position,
     * collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions with walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check for collision with the paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check for collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
        
        // Check if ball falls below the paddle
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position for demo purposes
            ball.resetPosition();
        }
    }
}