/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object in the game. */
    private Paddle paddle;
    
    /** The ball object in the game. */
    private Ball ball;
    
    /** Array of bricks in the game. */
    private Brick[] bricks;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 60;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Gap between bricks. */
    private static final int BRICK_GAP = 5;
    
    /** X position of the first brick. */
    private static final int BRICK_START_X = 50;
    
    /** Y position of the first brick. */
    private static final int BRICK_START_Y = 50;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int index = 0;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = BRICK_START_X + col * (BRICK_WIDTH + BRICK_GAP);
                int y = BRICK_START_Y + row * (BRICK_HEIGHT + BRICK_GAP);
                this.bricks[index++] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating paddle position, ball position,
     * checking collisions, and checking for win/lose conditions.
     */
    public void update() {
        // Update the paddle
        paddle.move();
        
        // Update the ball
        ball.move();
        
        // Check for collisions between ball and bricks
        checkBrickCollisions();
        
        // Check for collisions between ball and walls
        checkWallCollisions();
        
        // Check for collisions between ball and paddle
        checkPaddleCollision();
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (brick.isDestroyed()) {
                continue;
            }
            
            if (ball.intersects(brick)) {
                brick.destroy();
                ball.bounce();
                break;
            }
        }
    }
    
    /**
     * Checks for collisions between the ball and walls.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getWidth()) {
            ball.bounceX();
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check bottom wall (lose condition)
        if (ball.getY() >= WINDOW_HEIGHT) {
            // Game over logic would go here
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
    }
}