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
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /**
     * Constructor for the Game class.
     * Initializes the game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Creates bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickIndex = row * BRICK_COLS + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                
                // Create brick with different colors for each row
                bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT, row);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once
        update();
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of the paddle, ball, and bricks,
     * and handles collisions.
     */
    public void update() {
        // Update the paddle
        paddle.move();
        
        // Update the ball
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
     * Handles collisions with the walls.
     * Makes the ball bounce off the edges of the window.
     */
    private void handleWallCollisions() {
        // Left and right wall collisions
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() >= WINDOW_HEIGHT - ball.getSize()) {
            // In a full implementation, this would trigger a game over
            System.out.println("Game Over!");
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
            
            // Add some angle based on where the ball hits the paddle
            double relativeIntersectX = (paddle.getX() + paddle.getWidth() / 2) - (ball.getX() + ball.getSize() / 2);
            double normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth() / 2);
            double bounceAngle = normalizedRelativeIntersectionX * Math.PI / 4; // Max 45 degree angle
            
            // Adjust ball velocity based on hit position
            ball.setVelocityX(Math.sin(bounceAngle) * ball.getSpeed());
            ball.setVelocityY(-Math.abs(ball.getVelocityY()));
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
                break; // Only handle one collision per frame
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
     * If so, prints a win message.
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
            System.out.println("You Win!");
        }
    }
}