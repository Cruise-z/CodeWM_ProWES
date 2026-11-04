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
    
    /**
     * Constructor for the Game class.
     * Initializes game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Sets up the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = (WINDOW_WIDTH - (BRICKS_PER_ROW * (BRICK_WIDTH + BRICK_SPACING) - BRICK_SPACING)) / 2;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int brickIndex = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game by initiating the game loop.
     * In a real implementation, this would start a continuous game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just print a message
        System.out.println("Game started");
    }
    
    /**
     * Updates the game state.
     * This method would typically be called in a game loop to update all game objects.
     */
    public void update() {
        // Update the paddle
        paddle.move();
        
        // Update the ball
        ball.move();
        
        // Handle ball bouncing
        handleBallBouncing();
        
        // Check for brick collisions
        checkBrickCollisions();
    }
    
    /**
     * Handles ball bouncing off walls and paddle.
     * Checks for collisions with the window boundaries and paddle.
     */
    private void handleBallBouncing() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.bounce(true); // true for horizontal bounce
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounce(false); // false for vertical bounce
        }
        
        // Bounce off paddle
        if (ball.intersects(paddle)) {
            ball.bounce(false); // Vertical bounce when hitting paddle
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     * Destroys bricks that are hit by the ball.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark brick as destroyed
                ball.bounce(false); // Vertical bounce when hitting brick
                break; // Only one collision at a time
            }
        }
    }
}