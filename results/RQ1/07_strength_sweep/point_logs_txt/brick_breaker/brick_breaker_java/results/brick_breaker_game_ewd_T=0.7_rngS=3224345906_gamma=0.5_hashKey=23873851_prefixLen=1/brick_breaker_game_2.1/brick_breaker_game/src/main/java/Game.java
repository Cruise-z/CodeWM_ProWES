/**
 * Game class that manages the game state and logic.
 * This class coordinates the paddle, ball, and bricks during gameplay.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Gap between bricks. */
    private static final int BRICK_GAP = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /**
     * Constructor for the Game class.
     * Initializes the paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int startX = BRICK_GAP;
        int startY = BRICK_GAP;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int index = row * BRICK_COLS + col;
                bricks[index] = new Brick(
                    startX + col * (BRICK_WIDTH + BRICK_GAP),
                    startY + row * (BRICK_HEIGHT + BRICK_GAP),
                    BRICK_WIDTH,
                    BRICK_HEIGHT
                );
            }
        }
    }
    
    /**
     * Starts the game by initializing the game state and entering the main loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the movement of the paddle and ball,
     * checks for collisions, and updates the bricks.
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
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= GAME_HEIGHT - ball.getSize()) {
            // Game over logic would go here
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
     * Checks for collisions between the ball and the bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break; // Only process one collision per frame
            }
        }
    }
}