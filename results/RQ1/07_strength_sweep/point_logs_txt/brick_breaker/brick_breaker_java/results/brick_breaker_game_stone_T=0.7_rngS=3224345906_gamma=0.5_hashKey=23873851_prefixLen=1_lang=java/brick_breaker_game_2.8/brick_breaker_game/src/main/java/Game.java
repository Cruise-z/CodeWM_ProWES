/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, including the paddle, ball, and bricks.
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
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final int INITIAL_BALL_SPEED = 3;
    
    /**
     * Constructor for the Game class.
     * Initializes the game objects and sets up the initial game state.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_GAP;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                this.bricks[i * BRICK_COLS + j] = new Brick(
                    brickX, 
                    brickY, 
                    BRICK_WIDTH, 
                    BRICK_HEIGHT
                );
                brickX += BRICK_WIDTH + BRICK_GAP;
            }
            brickX = BRICK_GAP;
            brickY += BRICK_HEIGHT + BRICK_GAP;
        }
    }
    
    /**
     * Starts the game by initializing the game state and beginning the update loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we'll just call update once to initialize the state
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles all the game logic updates including:
     * - Moving the paddle
     * - Moving the ball
     * - Checking for collisions
     * - Updating brick states
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check for ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check for ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                bricks[i] = null; // Mark brick as destroyed
                break;
            }
        }
        
        // Check if ball falls below the screen
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position
            ball.reset(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        }
    }
}