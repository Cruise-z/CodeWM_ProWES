/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, updates game objects, and handles game events.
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
    
    /** Gap between bricks */
    private static final int BRICK_GAP = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_GAP;
        int brickY = 50;
        
        for (int i = 0; i < bricks.length; i++) {
            // Calculate position for each brick
            if (i > 0 && i % BRICKS_PER_ROW == 0) {
                brickY += BRICK_HEIGHT + BRICK_GAP;
                brickX = BRICK_GAP;
            }
            
            bricks[i] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            brickX += BRICK_WIDTH + BRICK_GAP;
        }
    }
    
    /**
     * Starts the game by initializing the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the game logic including paddle movement,
     * ball movement, collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions with walls
        checkWallCollisions();
        
        // Check for collisions with bricks
        checkBrickCollisions();
        
        // Check for collisions with paddle
        checkPaddleCollision();
    }
    
    /**
     * Checks for collisions with the walls.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() - BALL_RADIUS <= 0 || ball.getX() + BALL_RADIUS >= WINDOW_WIDTH) {
            ball.bounce(true); // Horizontal bounce
        }
        
        // Check top wall
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.bounce(false); // Vertical bounce
        }
    }
    
    /**
     * Checks for collisions with bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.collidesWith(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounce(false); // Vertical bounce when hitting a brick
                break;
            }
        }
    }
    
    /**
     * Checks for collisions with the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.collidesWith(paddle)) {
            ball.bounce(false); // Vertical bounce when hitting the paddle
        }
    }
}