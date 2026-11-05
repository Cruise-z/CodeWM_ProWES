/**
 * Game class that manages the overall game state and logic.
 * This class coordinates between the paddle, ball, and bricks.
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
    
    /** Space between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial x position of the ball. */
    private static final int BALL_START_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball. */
    private static final int BALL_START_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball. */
    private static final int BALL_INITIAL_DX = 3;
    
    /** Initial y velocity of the ball. */
    private static final int BALL_INITIAL_DY = -3;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Initial x position of the paddle. */
    private static final int PADDLE_START_X = (WINDOW_WIDTH - PADDLE_WIDTH) / 2;
    
    /** Initial y position of the paddle. */
    private static final int PADDLE_START_Y = WINDOW_HEIGHT - 50;
    
    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize paddle
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, 
                                PADDLE_WIDTH, PADDLE_HEIGHT);
        
        // Initialize ball
        this.ball = new Ball(BALL_START_X, BALL_START_Y, 
                            BALL_RADIUS, BALL_INITIAL_DX, BALL_INITIAL_DY);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /**
     * Sets up the initial positions of all bricks.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[index] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This method is called every frame to update positions and handle collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball collisions with walls
        handleWallCollisions();
        
        // Handle ball collisions with paddle
        handlePaddleCollision();
        
        // Handle ball collisions with bricks
        handleBrickCollisions();
        
        // Check if all bricks are destroyed
        if (areAllBricksDestroyed()) {
            System.out.println("Congratulations! You won!");
        }
    }
    
    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
        // Left wall
        if (ball.getX() - ball.getRadius() <= 0) {
            ball.setDx(-ball.getDx());
            ball.setX(ball.getRadius()); // Prevent ball from sticking to wall
        }
        
        // Right wall
        if (ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.setDx(-ball.getDx());
            ball.setX(WINDOW_WIDTH - ball.getRadius()); // Prevent ball from sticking to wall
        }
        
        // Top wall
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.setDy(-ball.getDy());
            ball.setY(ball.getRadius()); // Prevent ball from sticking to wall
        }
        
        // Bottom wall - game over condition
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            System.out.println("Game Over!");
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Change ball direction based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            
            // Adjust angle based on hit position (center = straight up)
            double newAngle = Math.PI * (hitPosition - 0.5); // Range: -π/2 to π/2
            
            // Calculate new dx and dy
            double speed = Math.sqrt(ball.getDx() * ball.getDx() + ball.getDy() * ball.getDy());
            ball.setDx(speed * Math.sin(newAngle));
            ball.setDy(-speed * Math.cos(newAngle));
            
            // Ensure the ball doesn't get stuck inside the paddle
            if (ball.getDy() > 0) {
                ball.setDy(-ball.getDy());
            }
            
            // Move ball above the paddle to prevent multiple collisions
            ball.setY(paddle.getY() - ball.getRadius());
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball direction
                ball.setDy(-ball.getDy());
                
                // Move ball away from the brick to prevent multiple collisions
                if (ball.getDx() > 0) {
                    ball.setX(ball.getX() + ball.getRadius());
                } else {
                    ball.setX(ball.getX() - ball.getRadius());
                }
                break; // Only process one collision per frame
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
     *
     * @return true if all bricks are destroyed, false otherwise
     */
    private boolean areAllBricksDestroyed() {
        for (Brick brick : bricks) {
            if (brick != null) {
                return false;
            }
        }
        return true;
    }
}