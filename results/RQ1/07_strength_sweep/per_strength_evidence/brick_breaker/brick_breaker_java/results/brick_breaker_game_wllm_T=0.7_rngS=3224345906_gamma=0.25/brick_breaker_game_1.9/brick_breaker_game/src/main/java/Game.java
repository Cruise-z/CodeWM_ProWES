/**
 * Game class that manages the game state and logic.
 * This class coordinates the game elements including paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 60;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Initial x position of the first brick. */
    private static final int BRICK_START_X = 50;
    
    /** Initial y position of the first brick. */
    private static final int BRICK_START_Y = 50;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /**
     * Constructor for the Game class.
     * Initializes the game elements.
     */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        initializeBricks();
    }
    
    /**
     * Initializes the array of bricks.
     * Creates a grid of bricks at the top of the game area.
     */
    private void initializeBricks() {
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int index = 0;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = BRICK_START_X + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = BRICK_START_Y + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[index++] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of the paddle, ball, and checks for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        checkWallCollisions();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     * Reverses the ball's direction when it hits a wall.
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
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= WINDOW_HEIGHT - ball.getSize()) {
            // Reset ball position for demonstration purposes
            ball.resetPosition();
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     * Destroys bricks that are hit by the ball.
     */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (!brick.isDestroyed() && ball.intersects(brick)) {
                brick.destroy();
                ball.bounceY();
                break; // Only process one collision per frame for simplicity
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     * Reverses the ball's vertical direction when it hits the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
    }
}