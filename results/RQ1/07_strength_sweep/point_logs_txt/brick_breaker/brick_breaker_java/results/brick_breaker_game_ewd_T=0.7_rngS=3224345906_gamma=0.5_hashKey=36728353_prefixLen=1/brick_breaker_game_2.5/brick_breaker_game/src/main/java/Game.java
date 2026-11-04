/**
 * Game class that manages the game state and logic.
 * This class contains the main game loop and coordinates all game elements.
 */
public class Game {
    
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of bricks per row. */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /** Initial x position of the ball. */
    private static final int BALL_START_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball. */
    private static final int BALL_START_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball. */
    private static final double BALL_INITIAL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball. */
    private static final double BALL_INITIAL_DY = -BALL_SPEED;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 15;
    
    /** Y position of the paddle. */
    private static final int PADDLE_Y = WINDOW_HEIGHT - 50;
    
    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        initializeGameElements();
    }
    
    /**
     * Initializes all game elements such as paddle, ball, and bricks.
     */
    private void initializeGameElements() {
        // Initialize paddle
        paddle = new Paddle(PADDLE_WIDTH, PADDLE_HEIGHT, WINDOW_WIDTH / 2, PADDLE_Y);
        
        // Initialize ball
        ball = new Ball(BALL_RADIUS, BALL_START_X, BALL_START_Y, BALL_INITIAL_DX, BALL_INITIAL_DY);
        
        // Initialize bricks
        bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICKS_PER_ROW; j++) {
                bricks[i * BRICKS_PER_ROW + j] = new Brick(
                    BRICK_WIDTH, 
                    BRICK_HEIGHT, 
                    brickX, 
                    brickY
                );
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game by initializing and running the game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we just initialize the elements and update once
        update();
    }
    
    /**
     * Updates the game state.
     * This method is called repeatedly to update positions and handle collisions.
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
        
        // Check if all bricks are destroyed
        checkWinCondition();
    }
    
    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
        // Left and right wall collisions
        if (ball.getX() - ball.getRadius() <= 0 || 
            ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        
        // Top wall collision
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.bounceY();
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // For simplicity, we'll just reset the ball position
            // In a full implementation, this would end the game
            resetBall();
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Adjust the ball's vertical direction when it hits the paddle
            ball.bounceY();
            
            // Add some angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double newAngle = (hitPosition - 0.5) * Math.PI / 3; // Max 60 degree angle
            
            // Update ball direction based on hit position
            ball.setDx(Math.sin(newAngle) * BALL_SPEED);
            ball.setDy(-Math.abs(Math.cos(newAngle) * BALL_SPEED));
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break; // Only process one collision at a time
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
     */
    private void checkWinCondition() {
        boolean allDestroyed = true;
        for (Brick brick : bricks) {
            if (brick != null) {
                allDestroyed = false;
                break;
            }
        }
        
        if (allDestroyed) {
            // Win condition - reset the level or show win message
            resetLevel();
        }
    }
    
    /**
     * Resets the ball to its initial position.
     */
    private void resetBall() {
        ball.setX(BALL_START_X);
        ball.setY(BALL_START_Y);
        ball.setDx(BALL_INITIAL_DX);
        ball.setDy(BALL_INITIAL_DY);
    }
    
    /**
     * Resets the current level by reinitializing bricks and resetting ball.
     */
    private void resetLevel() {
        // Reinitialize bricks
        initializeGameElements();
    }
}