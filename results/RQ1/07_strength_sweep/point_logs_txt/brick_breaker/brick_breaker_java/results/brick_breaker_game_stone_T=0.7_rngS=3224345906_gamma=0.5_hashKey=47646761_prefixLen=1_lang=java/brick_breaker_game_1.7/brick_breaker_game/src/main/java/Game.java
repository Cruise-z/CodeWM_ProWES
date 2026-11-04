/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, updates game objects, and handles game flow.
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
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Initial speed of the ball */
    private static final double BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 30);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /** Initializes the bricks in a grid pattern */
    private void initializeBricks() {
        int startX = (WINDOW_WIDTH - (BRICKS_PER_ROW * (BRICK_WIDTH + BRICK_SPACING) - BRICK_SPACING)) / 2;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int brickIndex = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /** Starts the game by initializing and running the game loop */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once
        update();
    }
    
    /** Updates the game state including paddle, ball, and brick positions */
    public void update() {
        // Update paddle position (in a real implementation, this would be based on input)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball collision with walls
        handleWallCollisions();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
        
        // Handle ball collision with bricks
        handleBrickCollisions();
    }
    
    /** Handles collisions with the walls */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() <= 0) {
            ball.setDx(-ball.getDx());
        }
        
        // Right wall collision
        if (ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.setDx(-ball.getDx());
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.setDy(-ball.getDy());
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() >= WINDOW_HEIGHT) {
            // In a real implementation, this would trigger a game over
            System.out.println("Game Over!");
        }
    }
    
    /** Handles collision between ball and paddle */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Reverse the ball's vertical direction
            ball.setDy(-Math.abs(ball.getDy()));
            
            // Adjust horizontal direction based on where the ball hits the paddle
            double relativeIntersectX = (paddle.getX() + paddle.getWidth() / 2) - (ball.getX() + ball.getSize() / 2);
            double normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth() / 2);
            double bounceAngle = normalizedRelativeIntersectionX * Math.PI / 4; // Max 45 degree angle
            
            // Calculate new direction
            double newDx = BALL_SPEED * Math.sin(bounceAngle);
            double newDy = -BALL_SPEED * Math.cos(bounceAngle);
            
            ball.setDx(newDx);
            ball.setDy(newDy);
        }
    }
    
    /** Handles collisions between ball and bricks */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse the ball's direction
                ball.setDy(-ball.getDy());
                
                // Check if all bricks are destroyed
                if (areAllBricksDestroyed()) {
                    System.out.println("Congratulations! You Win!");
                }
                break; // Only handle one collision at a time
            }
        }
    }
    
    /** Checks if all bricks have been destroyed */
    private boolean areAllBricksDestroyed() {
        for (Brick brick : bricks) {
            if (brick != null) {
                return false;
            }
        }
        return true;
    }
}