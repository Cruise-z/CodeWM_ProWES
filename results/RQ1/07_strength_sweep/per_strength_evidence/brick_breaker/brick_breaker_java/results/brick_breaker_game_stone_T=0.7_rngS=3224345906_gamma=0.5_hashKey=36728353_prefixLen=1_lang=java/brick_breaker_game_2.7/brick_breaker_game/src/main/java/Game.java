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
     * Initializes the game by creating game objects.
     */
    public Game() {
        initializeBricks();
        paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_RADIUS, BALL_SPEED);
    }
    
    /**
     * Starts the game loop.
     */
    public void start() {
        // In a real implementation, this would contain the game loop
        // For now, we just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This method would typically be called repeatedly in a game loop.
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
    }
    
    /**
     * Initializes the array of bricks.
     */
    private void initializeBricks() {
        bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                bricks[index] = new Brick(
                    startX + col * (BRICK_WIDTH + BRICK_SPACING),
                    startY + row * (BRICK_HEIGHT + BRICK_SPACING),
                    BRICK_WIDTH,
                    BRICK_HEIGHT
                );
            }
        }
    }
    
    /**
     * Checks for collisions with walls and makes the ball bounce.
     */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() - ball.getRadius() <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(ball.getRadius()); // Prevent ball from going outside
        }
        
        // Right wall collision
        if (ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.setDX(-ball.getDX());
            ball.setX(WINDOW_WIDTH - ball.getRadius()); // Prevent ball from going outside
        }
        
        // Top wall collision
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.setDY(-ball.getDY());
            ball.setY(ball.getRadius()); // Prevent ball from going outside
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // In a real game, this would trigger game over logic
            // For now, we just reset the ball position
            ball.setX(WINDOW_WIDTH / 2);
            ball.setY(WINDOW_HEIGHT / 2);
            ball.setDX(BALL_SPEED); // Reset direction
            ball.setDY(-BALL_SPEED); // Reset direction
        }
    }
    
    /**
     * Checks for collision with the paddle and makes the ball bounce.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -PI/2 and PI/2
            
            // Update ball direction
            ball.setDX(Math.sin(angle) * BALL_SPEED);
            ball.setDY(-Math.abs(Math.cos(angle) * BALL_SPEED));
            
            // Move ball above paddle to prevent multiple collisions
            ball.setY(paddle.getY() - ball.getRadius());
        }
    }
    
    /**
     * Checks for collisions with bricks and destroys them.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Remove the brick from the array
                
                // Reverse ball direction
                ball.setDY(-ball.getDY());
                
                // Move ball away from the brick to prevent multiple collisions
                if (ball.getX() < bricks[i].getX() || ball.getX() > bricks[i].getX() + bricks[i].getWidth()) {
                    ball.setDX(-ball.getDX());
                } else {
                    ball.setDY(-ball.getDY());
                }
                break; // Only handle one collision at a time
            }
        }
    }
}