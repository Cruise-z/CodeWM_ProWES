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
        checkWallCollisions();
        
        // Check for collisions with bricks
        checkBrickCollisions();
        
        // Check for collisions with paddle
        checkPaddleCollision();
        
        // Check if ball is out of bounds
        if (ball.getY() > WINDOW_HEIGHT) {
            // Game over logic would go here
        }
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Left wall
        if (ball.getX() <= 0) {
            ball.setDX(-ball.getDX());
        }
        
        // Right wall
        if (ball.getX() >= WINDOW_WIDTH) {
            ball.setDX(-ball.getDX());
        }
        
        // Top wall
        if (ball.getY() <= 0) {
            ball.setDY(-ball.getDY());
        }
    }
    
    /**
     * Checks for collisions between the ball and the bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.setDY(-ball.getDY());
                break;
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.setDY(-Math.abs(ball.getDY()));
            
            // Adjust horizontal direction based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setDX(2.0 * hitPosition - 1.0); // Maps to [-1, 1]
        }
    }
}