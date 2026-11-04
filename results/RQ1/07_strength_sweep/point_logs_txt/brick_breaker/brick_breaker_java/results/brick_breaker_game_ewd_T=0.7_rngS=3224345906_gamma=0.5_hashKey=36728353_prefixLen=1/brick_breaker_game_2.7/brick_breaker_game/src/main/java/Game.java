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
    
    /** Initial x position of the paddle. */
    private static final int PADDLE_START_X = 350;
    
    /** Initial y position of the paddle. */
    private static final int PADDLE_START_Y = 550;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 10;
    
    /**
     * Initializes the game by creating game objects and setting their initial positions.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_RADIUS, BALL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = BRICK_SPACING;
        
        for (int i = 0; i < bricks.length; i++) {
            // Move to next row when we reach the end of current row
            if (i > 0 && i % BRICKS_PER_ROW == 0) {
                brickX = BRICK_SPACING;
                brickY += BRICK_HEIGHT + BRICK_SPACING;
            }
            
            this.bricks[i] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            brickX += BRICK_WIDTH + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game loop.
     * This method runs the main game loop where all updates happen.
     */
    public void start() {
        // In a real implementation, this would contain a game loop
        // For now, just perform an initial update
        update();
    }
    
    /**
     * Updates the game state.
     * This method is responsible for updating all game elements and checking for collisions.
     */
    public void update() {
        // Update the paddle position
        paddle.move();
        
        // Update the ball position
        ball.move();
        
        // Check for collisions with walls
        checkWallCollisions();
        
        // Check for collisions with paddle
        checkPaddleCollision();
        
        // Check for collisions with bricks
        checkBrickCollisions();
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() - ball.getRadius() <= 0 || ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.bounceHorizontal();
        }
        
        // Check top wall
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.bounceVertical();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // For simplicity, we'll just reset the ball position
            // In a full implementation, this would trigger a game over
            ball.resetPosition();
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPos = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.bounceVertical();
            // Adjust horizontal velocity based on where it hits the paddle
            ball.setVelocityX((hitPos - 0.5) * 4); // Adjust multiplier as needed
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (!bricks[i].isDestroyed() && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceVertical();
                break; // Only process one collision at a time
            }
        }
    }
}