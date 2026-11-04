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
    private static final int BRICK_WIDTH = (GAME_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /** Initial speed of the ball */
    private static final double BALL_INITIAL_SPEED = 3.0;
    
    /** Creates a new Game instance */
    public Game() {
        initializeBricks();
        initializePaddle();
        initializeBall();
    }
    
    /** Initializes the bricks array */
    private void initializeBricks() {
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_SPACING;
        int brickY = BRICK_SPACING;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks[i * BRICK_COLS + j] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /** Initializes the paddle */
    private void initializePaddle() {
        paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30, 100, 20);
    }
    
    /** Initializes the ball */
    private void initializeBall() {
        ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, 10, BALL_INITIAL_SPEED, BALL_INITIAL_SPEED);
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop,
     * but for this implementation we'll simulate the behavior.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating positions of game objects and checking for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check ball collision with walls
        checkWallCollisions();
        
        // Check ball collision with bricks
        checkBrickCollisions();
        
        // Check ball collision with paddle
        checkPaddleCollision();
    }
    
    /** Checks for collisions with walls */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= GAME_HEIGHT - ball.getSize()) {
            // Reset ball position for demo purposes
            ball.setX(GAME_WIDTH / 2);
            ball.setY(GAME_HEIGHT / 2);
            ball.setSpeed(BALL_INITIAL_SPEED, BALL_INITIAL_SPEED);
        }
    }
    
    /** Checks for collisions with bricks */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i].isDestroyed()) {
                continue;
            }
            
            if (ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                break; // Only handle one collision per frame
            }
        }
    }
    
    /** Checks for collision with paddle */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() + ball.getSize()/2 - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Set new velocity based on hit position
            double speed = Math.sqrt(ball.getSpeedX() * ball.getSpeedX() + ball.getSpeedY() * ball.getSpeedY());
            ball.setSpeedX(speed * Math.sin(angle));
            ball.setSpeedY(-speed * Math.cos(angle));
        }
    }
}