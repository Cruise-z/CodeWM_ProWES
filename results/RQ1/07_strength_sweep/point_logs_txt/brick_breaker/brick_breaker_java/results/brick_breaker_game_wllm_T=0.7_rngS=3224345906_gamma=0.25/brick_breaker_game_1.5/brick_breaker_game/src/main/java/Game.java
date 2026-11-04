/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object in the game */
    private Paddle paddle;
    
    /** The ball object in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLUMNS = 10;
    
    /** Default constructor initializes game objects */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLUMNS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /** Initializes the bricks in a grid pattern */
    private void initializeBricks() {
        int brickWidth = 50;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        int horizontalSpacing = 10;
        int verticalSpacing = 10;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int x = startX + col * (brickWidth + horizontalSpacing);
                int y = startY + row * (brickHeight + verticalSpacing);
                bricks[row * BRICK_COLUMNS + col] = new Brick(x, y, brickWidth, brickHeight);
            }
        }
    }
    
    /**
     * Starts the game by initializing the game state and entering the game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just simulate a basic game state
        update();
    }
    
    /**
     * Updates the game state.
     * This method would typically be called in a game loop.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions
        checkCollisions();
    }
    
    /** Checks for collisions between the ball and other game objects */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 800 - ball.getWidth()) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                // Remove the brick from the array
                bricks[i] = null;
                break;
            }
        }
    }
}