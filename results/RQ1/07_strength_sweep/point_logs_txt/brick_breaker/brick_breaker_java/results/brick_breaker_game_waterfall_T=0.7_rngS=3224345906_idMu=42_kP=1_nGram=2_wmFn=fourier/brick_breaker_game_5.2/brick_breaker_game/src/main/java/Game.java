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
        // Game loop - simplified for this implementation
        // In a real implementation, this would be a proper game loop
        // with update and render cycles
        update();
    }
    
    /** Updates the game state. */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball bouncing
        handleBallBouncing();
        
        // Check if ball hits any bricks
        checkBrickCollisions();
        
        // Check if ball goes out of bounds
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position
            ball.resetPosition();
        }
    }
    
    /** Handles ball bouncing off walls and ceiling. */
    private void handleBallBouncing() {
        // Bounce off left wall
        if (ball.getX() <= 0) {
            ball.setDirectionX(-ball.getDirectionX());
        }
        
        // Bounce off right wall
        if (ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.setDirectionX(-ball.getDirectionX());
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.setDirectionY(-ball.getDirectionY());
        }
    }
    
    /** Checks for collisions between the ball and bricks. */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.collidesWith(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball's Y direction
                ball.setDirectionY(-ball.getDirectionY());
                break;
            }
        }
    }
}