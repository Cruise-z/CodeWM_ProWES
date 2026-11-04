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
     * Initializes the bricks array with brick objects.
     */
    private void initializeBricks() {
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int startX = BRICK_GAP;
        int startY = 50;
        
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
     * Starts the game by initializing and running the main game loop.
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
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounce("x");
        }
        if (ball.getY() <= 0) {
            ball.bounce("y");
        }
        
        // Check for ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce("y");
        }
        
        // Check for ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounce("y");
                break;
            }
        }
        
        // Check if ball falls below the screen
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position or end game
            ball.reset();
        }
    }
}