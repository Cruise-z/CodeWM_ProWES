/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, updates game objects, and handles game flow.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that can be destroyed by the ball. */
    private Brick[] bricks;
    
    /** Default number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Default number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Default width of each brick. */
    private static final int BRICK_WIDTH = 50;
    
    /** Default height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Default gap between bricks. */
    private static final int BRICK_GAP = 5;
    
    /** Default initial x position of the paddle. */
    private static final int PADDLE_INITIAL_X = 250;
    
    /** Default initial y position of the paddle. */
    private static final int PADDLE_INITIAL_Y = 450;
    
    /** Default initial x position of the ball. */
    private static final int BALL_INITIAL_X = 300;
    
    /** Default initial y position of the ball. */
    private static final int BALL_INITIAL_Y = 300;
    
    /** Default width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Default height of the paddle. */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Default ball radius. */
    private static final int BALL_RADIUS = 10;
    
    /** Default ball speed. */
    private static final double BALL_SPEED = 2.0;
    
    /**
     * Constructor for the Game class.
     * Initializes the game objects with default values.
     */
    public Game() {
        initializeBricks();
        paddle = new Paddle(PADDLE_INITIAL_X, PADDLE_INITIAL_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(BALL_INITIAL_X, BALL_INITIAL_Y, BALL_RADIUS, BALL_SPEED);
    }
    
    /**
     * Initialize the array of bricks.
     * Creates a grid of bricks at the top of the screen.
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
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a full implementation, this would start the game loop
        // For now, we just print a message to indicate the game has started
        System.out.println("Brick Breaker game started!");
    }
    
    /**
     * Updates the game state.
     * This method would typically handle game logic such as:
     * - Moving the paddle
     * - Moving the ball
     * - Handling collisions
     * - Checking for brick destruction
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing off walls
        handleWallCollisions();
        
        // Handle ball bouncing off paddle
        handlePaddleCollision();
        
        // Handle ball hitting bricks
        handleBrickCollisions();
    }
    
    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
        // Bounce off left and right walls
        if (ball.getX() <= ball.getRadius() || ball.getX() >= 600 - ball.getRadius()) {
            ball.bounceX();
        }
        
        // Bounce off top wall
        if (ball.getY() <= ball.getRadius()) {
            ball.bounceY();
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                bricks[i] = null; // Mark brick as destroyed
                break; // Only process one collision per frame
            }
        }
    }
}