/**
 * Game class manages the core game logic, state transitions, and result computation.
 * It coordinates between the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks to be broken by the ball. */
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
    private static final int BRICK_WIDTH = (GAME_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30, 100, 10);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, 5, 5);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern.
     */
    private void initializeBricks() {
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
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles movement, collision detection, and game logic.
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
        if (ball.getY() > GAME_HEIGHT) {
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
        if (ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.setDX(-ball.getDX());
        }
        // Top wall
        if (ball.getY() <= 0) {
            ball.setDY(-ball.getDY());
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.collidesWith(bricks[i])) {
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
        if (ball.collidesWith(paddle)) {
            ball.setDY(-Math.abs(ball.getDY()));
            
            // Adjust horizontal direction based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double newDirection = (hitPosition - 0.5) * 2; // Range from -1 to 1
            ball.setDX(5 * newDirection);
        }
    }
}