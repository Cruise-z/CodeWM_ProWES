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
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Default constructor initializes game objects */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /** Initialize the bricks in a grid pattern */
    private void initializeBricks() {
        int brickWidth = 50;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        int padding = 10;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = startX + col * (brickWidth + padding);
                int y = startY + row * (brickHeight + padding);
                bricks[row * BRICK_COLS + col] = new Brick(x, y, brickWidth, brickHeight);
            }
        }
    }
    
    /**
     * Start the game by initializing and beginning the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Update the game state including paddle, ball, and brick positions.
     * This method simulates one frame of the game.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions and handle bouncing
        checkCollisions();
        
        // Check if bricks are destroyed
        checkBrickDestruction();
    }
    
    /** Check for collisions between ball and other game objects */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
    }
    
    /** Check if any bricks have been destroyed */
    private void checkBrickDestruction() {
        for (Brick brick : bricks) {
            if (brick != null && ball.intersects(brick)) {
                brick.destroy();
                ball.bounceY();
            }
        }
    }
}