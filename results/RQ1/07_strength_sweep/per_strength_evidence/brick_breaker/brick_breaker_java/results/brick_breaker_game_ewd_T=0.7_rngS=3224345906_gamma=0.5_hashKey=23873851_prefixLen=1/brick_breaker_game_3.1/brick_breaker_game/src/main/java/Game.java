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
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /**
     * Constructor for the Game class.
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize paddle
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 30);
        
        // Initialize ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_GAP;
        int brickY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                this.bricks[row * BRICK_COLS + col] = new Brick(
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
     * Starts the game by initializing the game state and entering the main game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This method would typically be called repeatedly in a game loop.
     */
    public void update() {
        // Update paddle position (in a real implementation, this would respond to user input)
        paddle.move();
        
        // Update ball position and handle collisions
        ball.move();
        
        // Handle ball collision with walls
        if (ball.getX() - BALL_RADIUS <= 0 || ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.bounce("x");
        }
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.bounce("y");
        }
        
        // Handle ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce("y");
        }
        
        // Handle ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounce("y");
                break;
            }
        }
    }
}