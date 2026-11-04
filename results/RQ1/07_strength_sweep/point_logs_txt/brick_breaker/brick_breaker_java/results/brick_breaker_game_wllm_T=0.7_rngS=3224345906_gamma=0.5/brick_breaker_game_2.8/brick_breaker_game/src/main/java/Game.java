/**
 * Game class manages the core game logic, including paddle, ball, and brick interactions.
 * It controls the game state and updates the game elements each frame.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks that the player needs to destroy. */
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
    
    /** Initial x position of the paddle. */
    private static final int PADDLE_START_X = 350;
    
    /** Initial y position of the paddle. */
    private static final int PADDLE_START_Y = 550;
    
    /** Initial x position of the ball. */
    private static final int BALL_START_X = 400;
    
    /** Initial y position of the ball. */
    private static final int BALL_START_Y = 300;
    
    /** Initial x velocity of the ball. */
    private static final int BALL_VELOCITY_X = 3;
    
    /** Initial y velocity of the ball. */
    private static final int BALL_VELOCITY_Y = -3;
    
    /** Constructor initializes the game components. */
    public Game() {
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y);
        this.ball = new Ball(BALL_START_X, BALL_START_Y, BALL_VELOCITY_X, BALL_VELOCITY_Y);
        initializeBricks();
    }
    
    /** Initializes the array of bricks at the top of the game area. */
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
    
    /** Starts the game loop. */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just call update once to show initial state
        update();
    }
    
    /** Updates the game state including paddle, ball, and brick positions. */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball collision with walls
        handleWallCollisions();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
        
        // Handle ball collision with bricks
        handleBrickCollisions();
    }
    
    /** Handles collisions between the ball and game walls. */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() <= 0) {
            ball.setVelocityX(-ball.getVelocityX());
            ball.setX(0);
        }
        
        // Right wall collision
        if (ball.getX() >= GAME_WIDTH - ball.getWidth()) {
            ball.setVelocityX(-ball.getVelocityX());
            ball.setX(GAME_WIDTH - ball.getWidth());
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.setVelocityY(-ball.getVelocityY());
            ball.setY(0);
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() >= GAME_HEIGHT) {
            // Reset ball position for demo purposes
            ball.setX(BALL_START_X);
            ball.setY(BALL_START_Y);
            ball.setVelocityX(BALL_VELOCITY_X);
            ball.setVelocityY(BALL_VELOCITY_Y);
        }
    }
    
    /** Handles collision between the ball and the paddle. */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            int paddleCenter = paddle.getX() + paddle.getWidth() / 2;
            int ballCenter = ball.getX() + ball.getWidth() / 2;
            int diff = ballCenter - paddleCenter;
            
            // Adjust vertical velocity based on where the ball hits the paddle
            ball.setVelocityY(-Math.abs(ball.getVelocityY()));
            
            // Adjust horizontal velocity based on where the ball hits the paddle
            ball.setVelocityX(diff / 10);
        }
    }
    
    /** Handles collision between the ball and bricks. */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball's vertical direction
                ball.setVelocityY(-ball.getVelocityY());
                
                // Optional: Add score or other effects here
                
                // Break early since only one brick is hit per frame
                break;
            }
        }
    }
}