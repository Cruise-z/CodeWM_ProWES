/**
 * Game class manages the core game logic, including paddle, ball, and brick interactions.
 * It controls the game state and updates the game elements each frame.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor initializes the game components. */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, INITIAL_BALL_SPEED);
        initializeBricks();
    }
    
    /** Initializes the array of bricks at the top of the screen. */
    private void initializeBricks() {
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks[row * BRICK_COLS + col] = new Brick(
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
    
    /** Starts the game loop. */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just call update once to demonstrate functionality
        update();
    }
    
    /** Updates the game state by moving objects and checking collisions. */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions
        checkCollisions();
    }
    
    /** Checks for collisions between the ball and other game objects. */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Adjust ball direction based on where it hits the paddle
            double relativeIntersectX = (paddle.getX() + paddle.getWidth() / 2) - ball.getX();
            double normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth() / 2);
            double bounceAngle = normalizedRelativeIntersectionX * Math.PI / 4; // Max 45 degree angle
            
            ball.setDirection(Math.sin(bounceAngle), -Math.cos(bounceAngle));
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
        
        // Check if ball is out of bounds (bottom of screen)
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position
            ball.resetPosition(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        }
    }
}