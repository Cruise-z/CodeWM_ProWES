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
    
    /** Initial speed of the ball */
    private static final double BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 30);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /** Initializes the bricks in the game */
    private void initializeBricks() {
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
     * Starts the game by initializing and running the game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state including paddle, ball, and brick positions.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball collisions with walls
        handleWallCollisions();
        
        // Handle ball collisions with bricks
        handleBrickCollisions();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
    }
    
    /** Handles collisions between the ball and the walls */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() <= 0) {
            ball.setDx(-ball.getDx());
            ball.setX(0);
        }
        
        // Right wall collision
        if (ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.setDx(-ball.getDx());
            ball.setX(WINDOW_WIDTH - ball.getSize());
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.setDy(-ball.getDy());
            ball.setY(0);
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() >= WINDOW_HEIGHT) {
            // Reset ball position for demo purposes
            ball.setX(WINDOW_WIDTH / 2);
            ball.setY(WINDOW_HEIGHT / 2);
            ball.setDx(BALL_SPEED);
            ball.setDy(BALL_SPEED);
        }
    }
    
    /** Handles collisions between the ball and bricks */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball direction
                ball.setDy(-ball.getDy());
                
                // Break after first collision for simplicity
                break;
            }
        }
    }
    
    /** Handles collision between the ball and the paddle */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() + ball.getSize()/2) - (paddle.getX() + paddle.getWidth()/2);
            double normalizedHit = hitPosition / (paddle.getWidth()/2);
            
            // Adjust the ball's vertical direction
            ball.setDy(-Math.abs(ball.getDy()));
            
            // Adjust horizontal direction based on where it hits the paddle
            ball.setDx(normalizedHit * 2);
        }
    }
}