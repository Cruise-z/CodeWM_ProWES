/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, updates game objects, and handles game flow.
 */
public class Game {
    /** The paddle object in the game */
    private Paddle paddle;
    
    /** The ball object in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Width of the game area */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double BALL_SPEED = 3.0;
    
    /** Initial x position of the ball */
    private static final int BALL_START_X = GAME_WIDTH / 2;
    
    /** Initial y position of the ball */
    private static final int BALL_START_Y = GAME_HEIGHT / 2;
    
    /** Initial x velocity of the ball */
    private static final double BALL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball */
    private static final double BALL_DY = -BALL_SPEED;
    
    /** Initial x position of the paddle */
    private static final int PADDLE_START_X = GAME_WIDTH / 2 - 50;
    
    /** Initial y position of the paddle */
    private static final int PADDLE_START_Y = GAME_HEIGHT - 50;
    
    /** Width of the paddle */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Creates a new Game instance */
    public Game() {
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        this.ball = new Ball(BALL_START_X, BALL_START_Y, BALL_RADIUS, BALL_DX, BALL_DY);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Creates a grid of bricks at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop,
     * but for simplicity, we're just calling update once here.
     */
    public void start() {
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating the positions of the ball and paddle,
     * checking for collisions, and destroying bricks when hit.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions with walls
        checkWallCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Left wall
        if (ball.getX() - ball.getRadius() <= 0) {
            ball.setDx(-ball.getDx());
            ball.setX(ball.getRadius()); // Prevent sticking to wall
        }
        
        // Right wall
        if (ball.getX() + ball.getRadius() >= GAME_WIDTH) {
            ball.setDx(-ball.getDx());
            ball.setX(GAME_WIDTH - ball.getRadius()); // Prevent sticking to wall
        }
        
        // Top wall
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.setDy(-ball.getDy());
            ball.setY(ball.getRadius()); // Prevent sticking to wall
        }
        
        // Bottom wall - game over condition
        if (ball.getY() + ball.getRadius() >= GAME_HEIGHT) {
            // Reset ball position for demonstration
            ball.setX(BALL_START_X);
            ball.setY(BALL_START_Y);
            ball.setDx(BALL_DX);
            ball.setDy(BALL_DY);
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double relativeIntersectX = (paddle.getX() + paddle.getWidth() / 2) - ball.getX();
            double normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth() / 2);
            double bounceAngle = normalizedRelativeIntersectionX * Math.PI / 4; // Max 45 degrees
            
            // Update ball direction
            ball.setDx(-Math.sin(bounceAngle) * BALL_SPEED);
            ball.setDy(-Math.cos(bounceAngle) * BALL_SPEED);
            
            // Ensure ball moves upward after hitting paddle
            if (ball.getDy() > 0) {
                ball.setDy(-ball.getDy());
            }
            
            // Move ball above paddle to prevent multiple collisions
            ball.setY(paddle.getY() - ball.getRadius());
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball's vertical direction
                ball.setDy(-ball.getDy());
                
                // Optional: Add score increment here
                break; // Only process one collision per frame for simplicity
            }
        }
    }
}