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
    
    /** Horizontal spacing between bricks */
    private static final int BRICK_SPACING_X = 5;
    
    /** Vertical spacing between bricks */
    private static final int BRICK_SPACING_Y = 5;
    
    /** Initial Y position for the first row of bricks */
    private static final int BRICK_START_Y = 50;
    
    /**
     * Constructor for the Game class.
     * Initializes game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize the bricks array
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        
        // Create bricks in a grid pattern
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int x = col * (BRICK_WIDTH + BRICK_SPACING_X) + BRICK_SPACING_X;
                int y = row * (BRICK_HEIGHT + BRICK_SPACING_Y) + BRICK_START_Y;
                this.bricks[row * BRICKS_PER_ROW + col] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game by initializing the game loop.
     * In a real implementation, this would start a game loop.
     */
    public void start() {
        // In a full implementation, this would start the game loop
        // For now, we'll just call update once
        update();
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of the paddle, ball,
     * checks for collisions, and handles brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check for ball collision with the paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check for ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
        
        // Check if ball goes below the screen (game over condition)
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position
            ball.reset();
        }
    }
}