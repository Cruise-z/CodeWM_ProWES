/**
 * Game class manages the overall game state and logic.
 * It coordinates between the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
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
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Default constructor initializes game components. */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /** Initializes the bricks in a grid pattern at the top of the screen. */
    private void initializeBricks() {
        int startX = BRICK_GAP;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_GAP);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_GAP);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /** Starts the game loop. */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate the basic functionality
        update();
    }
    
    /** Updates the game state. */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing
        handleBallBouncing();
        
        // Check for brick collisions
        checkBrickCollisions();
    }
    
    /** Handles the bouncing of the ball off walls and the paddle. */
    private void handleBallBouncing() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.bounce(true); // true for horizontal bounce
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounce(false); // false for vertical bounce
        }
        
        // Bounce off paddle
        if (ball.intersects(paddle)) {
            ball.bounce(false); // bounce off paddle (vertical)
        }
    }
    
    /** Checks for collisions with bricks and removes them if hit. */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark as destroyed
                ball.bounce(false); // Bounce off brick (vertical)
                break; // Only one collision per frame
            }
        }
    }
}