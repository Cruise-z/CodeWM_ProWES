/**
 * Game class manages the core game logic, state transitions, and result computation.
 * It coordinates between the paddle, ball, and bricks to run the game loop.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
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
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final int INITIAL_BALL_SPEED = 5;
    
    /** Default constructor initializes the game components. */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /** Initializes the bricks in a grid pattern at the top of the screen. */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /** Starts the game loop. */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /** Updates the game state including paddle, ball, and brick positions. */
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
    
    /** Handles collisions with the walls. */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() - BALL_RADIUS <= 0) {
            ball.setDX(-ball.getDX());
        }
        
        // Right wall collision
        if (ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.setDX(-ball.getDX());
        }
        
        // Top wall collision
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.setDY(-ball.getDY());
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() + BALL_RADIUS >= GAME_HEIGHT) {
            // Reset ball position for demo purposes
            ball.setX(GAME_WIDTH / 2);
            ball.setY(GAME_HEIGHT / 2);
        }
    }
    
    /** Handles collision with the paddle. */
    private void handlePaddleCollision() {
        // Simple collision detection between ball and paddle
        if (ball.getY() + BALL_RADIUS >= paddle.getY() - paddle.getHeight() / 2 &&
            ball.getY() - BALL_RADIUS <= paddle.getY() + paddle.getHeight() / 2 &&
            ball.getX() >= paddle.getX() - paddle.getWidth() / 2 &&
            ball.getX() <= paddle.getX() + paddle.getWidth() / 2) {
            
            // Reverse vertical direction
            ball.setDY(-ball.getDY());
            
            // Add some horizontal movement based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / (paddle.getWidth() / 2);
            ball.setDX(hitPosition * INITIAL_BALL_SPEED);
        }
    }
    
    /** Handles collisions with bricks. */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].isDestroyed()) {
                continue;
            }
            
            // Simple collision detection between ball and brick
            if (ball.getY() - BALL_RADIUS <= bricks[i].getY() + bricks[i].getHeight() &&
                ball.getY() + BALL_RADIUS >= bricks[i].getY() &&
                ball.getX() >= bricks[i].getX() &&
                ball.getX() <= bricks[i].getX() + bricks[i].getWidth()) {
                
                // Mark brick as destroyed
                bricks[i].destroy();
                
                // Reverse vertical direction
                ball.setDY(-ball.getDY());
                
                // Break out of loop since only one collision per frame
                break;
            }
        }
    }
}