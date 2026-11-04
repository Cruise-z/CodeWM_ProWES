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
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;

    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICKS_PER_ROW; j++) {
                this.bricks[i * BRICKS_PER_ROW + j] = new Brick(
                    brickX, 
                    brickY, 
                    BRICK_WIDTH, 
                    BRICK_HEIGHT
                );
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }

    /**
     * Starts the game by initializing the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once
        update();
    }

    /**
     * Updates the game state including paddle, ball, and brick positions.
     * This method should be called every frame/update cycle.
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
     * Handles collisions between the ball and the game walls.
     */
    private void handleWallCollisions() {
        // Check left and right wall collisions
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.bounce(true); // Bounce horizontally
        }
        
        // Check top wall collision
        if (ball.getY() <= 0) {
            ball.bounce(false); // Bounce vertically
        }
        
        // Check bottom wall collision (game over condition)
        if (ball.getY() >= WINDOW_HEIGHT - ball.getSize()) {
            // For simplicity, we'll just reset the ball position
            // In a full implementation, this would trigger a game over
            ball.resetPosition();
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
                ball.bounce(false); // Bounce vertically when hitting a brick
                break; // Only one collision per update cycle
            }
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounce(false); // Bounce vertically off the paddle
            
            // Adjust ball's horizontal speed based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setDirectionX((hitPosition - 0.5) * 2); // Range from -1 to 1
        }
    }
}