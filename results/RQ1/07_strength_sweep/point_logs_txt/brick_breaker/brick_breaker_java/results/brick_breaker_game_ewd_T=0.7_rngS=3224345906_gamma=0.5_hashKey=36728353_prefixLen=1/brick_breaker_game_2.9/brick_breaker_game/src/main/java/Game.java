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
            // Move to next row when reaching end of current row
            if (i > 0 && i % BRICKS_PER_ROW == 0) {
                brickY += BRICK_HEIGHT + BRICK_SPACING;
                brickX = BRICK_SPACING;
            }
            
            this.bricks[i] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            brickX += BRICK_WIDTH + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game by initializing and running the game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This method is called repeatedly to update positions and handle collisions.
     */
    public void update() {
        // Update the paddle position (in a real game this would respond to input)
        paddle.move();
        
        // Update the ball position and handle collisions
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
            // Reset ball position or end game
            ball.resetPosition();
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPos = (ball.getX() - paddle.getX()) / paddle.getWidth();
            // Adjust bounce direction
            ball.bounceVertical();
            
            // Add some angle variation based on where the ball hits the paddle
            if (hitPos < 0.3) {
                ball.setAngle(-0.8); // More leftward
            } else if (hitPos > 0.7) {
                ball.setAngle(0.8); // More rightward
            } else {
                ball.setAngle(0.0); // Straight up
            }
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (!bricks[i].isDestroyed() && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceVertical();
                
                // Check if all bricks are destroyed
                boolean allDestroyed = true;
                for (Brick brick : bricks) {
                    if (!brick.isDestroyed()) {
                        allDestroyed = false;
                        break;
                    }
                }
                
                if (allDestroyed) {
                    // All bricks destroyed - reset level or win condition
                    resetLevel();
                }
                break; // Only process one collision at a time
            }
        }
    }
    
    /**
     * Resets the level by repositioning bricks and resetting ball position.
     */
    private void resetLevel() {
        // Reposition bricks
        int brickX = BRICK_SPACING;
        int brickY = BRICK_SPACING;
        
        for (int i = 0; i < bricks.length; i++) {
            // Move to next row when reaching end of current row
            if (i > 0 && i % BRICKS_PER_ROW == 0) {
                brickY += BRICK_HEIGHT + BRICK_SPACING;
                brickX = BRICK_SPACING;
            }
            
            bricks[i].reset(brickX, brickY);
            brickX += BRICK_WIDTH + BRICK_SPACING;
        }
        
        // Reset ball position
        ball.resetPosition();
    }
}