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
    private static final double BALL_SPEED = 3.0;

    /**
     * Constructor for the Game class.
     * Initializes game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 30);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks array with positioned bricks.
     */
    private void initializeBricks() {
        int startX = (WINDOW_WIDTH - (BRICKS_PER_ROW * (BRICK_WIDTH + BRICK_SPACING) - BRICK_SPACING)) / 2;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[index] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game by initiating the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles game logic such as moving objects,
     * checking collisions, and updating the game state.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        checkWallCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
        
        // Check if ball is out of bounds
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position or handle game over
            ball.reset(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        }
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Add some angle variation based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setAngle(hitPosition - 0.5); // Adjust angle based on hit position
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break; // Only one brick can be hit at a time
            }
        }
    }
}