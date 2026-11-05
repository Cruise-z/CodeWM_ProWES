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
    
    /** Speed of the paddle */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor for the Game class.
     * Initializes the game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, 
                                PADDLE_WIDTH, PADDLE_HEIGHT, PADDLE_SPEED);
        
        // Initialize the ball
        this.ball = new Ball(BALL_START_X, BALL_START_Y, 
                            BALL_RADIUS, BALL_DX, BALL_DY);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Creates a grid of bricks at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                
                // Create brick at position (brickX, brickY)
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, 
                                                          BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just print a message indicating the game has started
        System.out.println("Game started");
        
        // Update the game state once to initialize everything
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating the positions of the paddle, ball,
     * checking for collisions, and updating the bricks.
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
            ball.bounceX();
        }
        
        // Check top wall
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.bounceY();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // For simplicity, we'll just reset the ball position
            // In a full implementation, this would trigger game over logic
            resetBall();
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     * Reverses the ball's vertical direction if a collision occurs.
     */
    private void checkPaddleCollision() {
        // Simple collision detection with paddle
        if (ball.getY() + ball.getRadius() >= paddle.getY() &&
            ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight() &&
            ball.getX() >= paddle.getX() &&
            ball.getX() <= paddle.getX() + paddle.getWidth()) {
            
            // Reverse the ball's vertical direction
            ball.bounceY();
            
            // Add some angle based on where the ball hits the paddle
            double relativeIntersectX = (paddle.getX() + paddle.getWidth()/2) - ball.getX();
            double normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth()/2);
            double bounceAngle = normalizedRelativeIntersectionX * Math.PI/4; // Max 45 degree angle
            
            // Adjust ball velocity based on where it hit the paddle
            ball.setDx(-Math.sin(bounceAngle) * BALL_SPEED);
            ball.setDy(-Math.cos(bounceAngle) * BALL_SPEED);
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     * Destroys bricks that are hit by the ball.
     */
    private void checkBrickCollisions() {
        // Iterate through all bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null) { // Check if brick exists
                // Simple rectangle collision detection
                if (ball.getX() + ball.getRadius() >= bricks[i].getX() &&
                    ball.getX() - ball.getRadius() <= bricks[i].getX() + bricks[i].getWidth() &&
                    ball.getY() + ball.getRadius() >= bricks[i].getY() &&
                    ball.getY() - ball.getRadius() <= bricks[i].getY() + bricks[i].getHeight()) {
                    
                    // Destroy the brick
                    bricks[i].destroy();
                    bricks[i] = null; // Mark as destroyed
                    
                    // Reverse ball direction
                    ball.bounceY();
                }
            }
        }
    }
    
    /**
     * Resets the ball to its starting position.
     */
    private void resetBall() {
        ball.setX(BALL_START_X);
        ball.setY(BALL_START_Y);
        ball.setDx(BALL_DX);
        ball.setDy(BALL_DY);
    }
}