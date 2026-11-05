/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, updates game objects, and handles game flow.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLUMNS = 10;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = (WINDOW_WIDTH - (BRICK_COLUMNS + 1) * BRICK_SPACING) / BRICK_COLUMNS;
    
    /**
     * Constructor for the Game class.
     * Initializes the game objects and sets up the initial game state.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLUMNS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Sets up the position and status for each brick.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[row * BRICK_COLUMNS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically be called once at the beginning of the game.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just print a message indicating the game has started
        System.out.println("Brick Breaker game started!");
    }
    
    /**
     * Updates the game state.
     * This method would typically be called every frame to update game objects.
     */
    public void update() {
        // Update paddle position (assuming it's controlled elsewhere)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball bouncing off walls
        handleWallBouncing();
        
        // Handle ball bouncing off paddle
        handlePaddleCollision();
        
        // Handle ball hitting bricks
        handleBrickCollision();
    }
    
    /**
     * Handles bouncing of the ball off the walls.
     */
    private void handleWallBouncing() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.bounce(true); // true for horizontal bounce
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounce(false); // false for vertical bounce
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            // Adjust bounce angle slightly based on hit position
            ball.setDirectionY(-Math.abs(ball.getDirectionY()));
            // Slightly adjust horizontal direction based on hit position
            double newDirectionX = (hitPosition - 0.5) * 0.2;
            ball.setDirectionX(newDirectionX);
        }
    }
    
    /**
     * Handles collision between the ball and bricks.
     */
    private void handleBrickCollision() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Bounce the ball
                ball.bounce(false); // Vertical bounce
                
                // Break out of loop since we only want to hit one brick per update
                break;
            }
        }
    }
    
    /**
     * Gets the paddle object.
     *
     * @return the paddle object
     */
    public Paddle getPaddle() {
        return paddle;
    }
    
    /**
     * Gets the ball object.
     *
     * @return the ball object
     */
    public Ball getBall() {
        return ball;
    }
    
    /**
     * Gets the array of bricks.
     *
     * @return the array of bricks
     */
    public Brick[] getBricks() {
        return bricks;
    }
}