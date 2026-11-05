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
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_GAP;
        int brickY = BRICK_GAP;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks[i * BRICK_COLS + j] = new Brick(brickX, brickY);
                brickX += BRICK_WIDTH + BRICK_GAP;
            }
            brickX = BRICK_GAP;
            brickY += BRICK_HEIGHT + BRICK_GAP;
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically be called once to begin gameplay.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we'll just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating positions of the paddle, ball, and checking for collisions.
     */
    public void update() {
        // Update paddle position (in a real game, this would be based on input)
        paddle.move();
        
        // Update ball position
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
            ball.bounce("horizontal");
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounce("vertical");
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= GAME_HEIGHT - ball.getSize()) {
            // In a full implementation, this would trigger a game over
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        // Simple collision detection between ball and paddle
        if (ball.intersects(paddle)) {
            ball.bounce("vertical");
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
                ball.bounce("vertical");
                break; // Only handle one collision per frame
            }
        }
    }
}