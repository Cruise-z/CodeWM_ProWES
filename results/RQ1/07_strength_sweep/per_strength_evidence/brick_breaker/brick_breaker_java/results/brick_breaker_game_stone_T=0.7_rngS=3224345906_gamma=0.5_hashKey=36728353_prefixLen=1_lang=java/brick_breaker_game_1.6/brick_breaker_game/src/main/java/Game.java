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
    private static final int BRICK_WIDTH = 75;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double BALL_SPEED = 3.0;
    
    /** Initial x position of the ball */
    private static final int BALL_START_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball */
    private static final int BALL_START_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball */
    private static final double BALL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball */
    private static final double BALL_DY = -BALL_SPEED;
    
    /** Initial x position of the paddle */
    private static final int PADDLE_START_X = WINDOW_WIDTH / 2 - 50;
    
    /** Initial y position of the paddle */
    private static final int PADDLE_START_Y = WINDOW_HEIGHT - 50;
    
    /** Width of the paddle */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor for the Game class.
     * Initializes game objects and sets up the initial game state.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, 
                                PADDLE_WIDTH, PADDLE_HEIGHT, PADDLE_SPEED);
        
        // Initialize the ball
        this.ball = new Ball(BALL_START_X, BALL_START_Y, 
                            BALL_RADIUS, BALL_DX, BALL_DY);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Sets up the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, 
                                                               BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop,
     * but for this implementation, it simply calls update once.
     */
    public void start() {
        // In a real game, this would contain the main game loop
        // For now, we just update once to show initial state
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the game logic including:
     * - Moving the paddle
     * - Moving the ball
     * - Checking for collisions
     * - Updating brick states
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions with walls
        checkWallCollisions();
        
        // Check for ball collisions with paddle
        checkPaddleCollision();
        
        // Check for ball collisions with bricks
        checkBrickCollisions();
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     * Reverses the ball's direction when it hits a wall.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() - ball.getRadius() <= 0 || 
            ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.reverseX();
        }
        
        // Check top wall
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.reverseY();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // In a full implementation, this would trigger game over
            // For now, we'll just reverse the Y direction
            ball.reverseY();
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     * Reverses the ball's vertical direction if a collision occurs.
     */
    private void checkPaddleCollision() {
        // Simple collision detection
        if (ball.intersects(paddle)) {
            // Reverse the Y direction to bounce the ball off the paddle
            ball.reverseY();
            
            // Adjust horizontal direction based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double newDx = (hitPosition - 0.5) * 4; // Adjust based on hit position
            ball.setDx(newDx);
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     * Removes bricks that are hit by the ball.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse the ball's Y direction
                ball.reverseY();
                
                // Break out of the loop since only one brick can be hit per frame
                break;
            }
        }
    }
}