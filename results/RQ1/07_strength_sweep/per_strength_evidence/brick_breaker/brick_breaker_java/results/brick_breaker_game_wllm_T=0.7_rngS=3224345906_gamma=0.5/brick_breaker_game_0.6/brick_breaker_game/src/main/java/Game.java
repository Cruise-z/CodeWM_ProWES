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
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_GAP;
        int brickY = 50;
        
        for (int i = 0; i < bricks.length; i++) {
            // Create a new brick at the current position
            bricks[i] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            
            // Move to the next position
            brickX += BRICK_WIDTH + BRICK_GAP;
            
            // If we've reached the end of a row, move to the next row
            if ((i + 1) % BRICKS_PER_ROW == 0) {
                brickX = BRICK_GAP;
                brickY += BRICK_HEIGHT + BRICK_GAP;
            }
        }
    }
    
    /**
     * Starts the game by initializing the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method is called every frame to update positions and handle collisions.
     */
    public void update() {
        // Update the paddle position
        paddle.move();
        
        // Update the ball position
        ball.move();
        
        // Handle ball collision with walls
        handleWallCollisions();
        
        // Handle ball collision with bricks
        handleBrickCollisions();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
    }
    
    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
        // Check for collision with left wall
        if (ball.getX() - BALL_RADIUS <= 0) {
            ball.setDx(-ball.getDx());
        }
        
        // Check for collision with right wall
        if (ball.getX() + BALL_RADIUS >= WINDOW_WIDTH) {
            ball.setDx(-ball.getDx());
        }
        
        // Check for collision with top wall
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.setDy(-ball.getDy());
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
        // Iterate through all bricks
        for (int i = 0; i < bricks.length; i++) {
            // Skip destroyed bricks
            if (bricks[i].isDestroyed()) {
                continue;
            }
            
            // Check if ball collides with brick
            if (ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                
                // Reverse ball's vertical direction
                ball.setDy(-ball.getDy());
                
                // Break out of the loop since only one brick can be hit at a time
                break;
            }
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        // Check if ball collides with paddle
        if (ball.intersects(paddle)) {
            // Calculate the angle of reflection based on where the ball hits the paddle
            double relativeIntersectX = (paddle.getX() + paddle.getWidth() / 2) - ball.getX();
            double normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth() / 2);
            double bounceAngle = normalizedRelativeIntersectionX * Math.PI / 4; // Max 45 degrees
            
            // Set new direction based on bounce angle
            ball.setDx(-Math.sin(bounceAngle) * INITIAL_BALL_SPEED);
            ball.setDy(-Math.cos(bounceAngle) * INITIAL_BALL_SPEED);
        }
    }
}