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
    
    /** Initial x position of the ball. */
    private static final int BALL_START_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball. */
    private static final int BALL_START_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball. */
    private static final double BALL_INITIAL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball. */
    private static final double BALL_INITIAL_DY = -BALL_SPEED;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 15;
    
    /** Y position of the paddle. */
    private static final int PADDLE_Y = WINDOW_HEIGHT - 50;
    
    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        initializeGameElements();
    }
    
    /**
     * Initializes all game elements such as paddle, ball, and bricks.
     */
    private void initializeGameElements() {
        // Initialize paddle
        paddle = new Paddle(WINDOW_WIDTH / 2 - PADDLE_WIDTH / 2, PADDLE_Y, 
                           PADDLE_WIDTH, PADDLE_HEIGHT);
        
        // Initialize ball
        ball = new Ball(BALL_START_X, BALL_START_Y, BALL_RADIUS, 
                       BALL_INITIAL_DX, BALL_INITIAL_DY);
        
        // Initialize bricks
        bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICKS_PER_ROW; j++) {
                bricks[i * BRICKS_PER_ROW + j] = new Brick(brickX, brickY, 
                                                           BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game by entering the main game loop.
     */
    public void start() {
        // In a real implementation, this would contain the main game loop
        // For now, we just initialize the elements and perform basic updates
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the logic of moving the paddle, ball,
     * checking collisions, and destroying bricks.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check ball collision with walls
        checkWallCollisions();
        
        // Check ball collision with paddle
        checkPaddleCollision();
        
        // Check ball collision with bricks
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
        if (ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.setDx(-ball.getDx());
            ball.setX(WINDOW_WIDTH - ball.getRadius()); // Prevent sticking to wall
        }
        
        // Top wall
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.setDy(-ball.getDy());
            ball.setY(ball.getRadius()); // Prevent sticking to wall
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.getDy() > 0 && 
            ball.getY() + ball.getRadius() >= paddle.getY() &&
            ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight() &&
            ball.getX() >= paddle.getX() && 
            ball.getX() <= paddle.getX() + paddle.getWidth()) {
            
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Update ball direction
            ball.setDx(Math.sin(angle) * BALL_SPEED);
            ball.setDy(-Math.abs(Math.cos(angle) * BALL_SPEED));
            
            // Move ball above paddle to prevent multiple collisions
            ball.setY(paddle.getY() - ball.getRadius());
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null) { // Check if brick exists
                if (ball.getX() + ball.getRadius() >= bricks[i].getX() &&
                    ball.getX() - ball.getRadius() <= bricks[i].getX() + bricks[i].getWidth() &&
                    ball.getY() + ball.getRadius() >= bricks[i].getY() &&
                    ball.getY() - ball.getRadius() <= bricks[i].getY() + bricks[i].getHeight()) {
                    
                    // Destroy the brick
                    bricks[i].destroy();
                    bricks[i] = null; // Remove reference
                    
                    // Reverse ball direction
                    ball.setDy(-ball.getDy());
                    
                    // Move ball away from brick to prevent multiple collisions
                    if (ball.getX() < bricks[i].getX()) {
                        ball.setX(bricks[i].getX() - ball.getRadius());
                    } else if (ball.getX() > bricks[i].getX() + bricks[i].getWidth()) {
                        ball.setX(bricks[i].getX() + bricks[i].getWidth() + ball.getRadius());
                    } else {
                        ball.setY(bricks[i].getY() - ball.getRadius());
                    }
                    break; // Break after first collision to avoid issues with multiple bricks
                }
            }
        }
    }
}