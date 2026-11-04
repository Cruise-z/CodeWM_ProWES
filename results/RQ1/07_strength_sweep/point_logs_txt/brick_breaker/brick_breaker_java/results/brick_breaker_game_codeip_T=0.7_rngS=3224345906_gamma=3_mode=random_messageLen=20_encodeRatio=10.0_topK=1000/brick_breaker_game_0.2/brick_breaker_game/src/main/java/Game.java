/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, updates game objects, and handles game flow.
 */
public class Game {
    /** The paddle object in the game */
    private Paddle paddle;
    
    /** The ball object in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Width of the game area */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final int INITIAL_BALL_SPEED = 3;
    
    /**
     * Constructor to initialize the game components
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 30);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop
     */
    public void start() {
        // Game loop would typically run here
        // For now, we'll just call update once
        update();
    }
    
    /**
     * Updates the game state
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball bouncing
        handleBallBouncing();
        
        // Check for brick collisions
        checkBrickCollisions();
        
        // Check if ball is out of bounds
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position
            ball.resetPosition(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        }
    }
    
    /**
     * Handles ball bouncing off walls and paddle
     */
    private void handleBallBouncing() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounceX();
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Bounce off paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            
            // Adjust ball direction based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            if (hitPosition < 0.25) {
                ball.setDirection(-1, -1); // Move left and up
            } else if (hitPosition < 0.5) {
                ball.setDirection(0, -1); // Move straight up
            } else if (hitPosition < 0.75) {
                ball.setDirection(1, -1); // Move right and up
            } else {
                ball.setDirection(1, -1); // Move right and up
            }
        }
    }
    
    /**
     * Checks for collisions with bricks
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
    }
}