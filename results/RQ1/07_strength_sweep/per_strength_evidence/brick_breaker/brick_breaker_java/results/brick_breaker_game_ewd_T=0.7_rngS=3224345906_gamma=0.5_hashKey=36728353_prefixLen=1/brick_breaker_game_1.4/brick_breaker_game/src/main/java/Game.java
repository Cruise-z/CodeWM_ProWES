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
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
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
    private static final int BALL_START_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball */
    private static final int BALL_START_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball */
    private static final double BALL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball */
    private static final double BALL_DY = -BALL_SPEED;
    
    /** Initial x position of the paddle */
    private static final int PADDLE_START_X = WINDOW_WIDTH / 2 - 50;
    
    /** Initial y position of the paddle */
    private static final int PADDLE_START_Y = WINDOW_HEIGHT - 50;
    
    /** Width of the paddle */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Creates a new Game instance */
    public Game() {
        initializeBricks();
        paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(BALL_START_X, BALL_START_Y, BALL_RADIUS, BALL_DX, BALL_DY);
    }
    
    /**
     * Initializes the bricks array with brick objects.
     */
    private void initializeBricks() {
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_SPACING;
        int brickY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game by initializing and running the game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we just initialize the game state
        update();
    }
    
    /**
     * Updates the game state including paddle, ball, and brick positions.
     * Handles collisions and game logic.
     */
    public void update() {
        // Update paddle position (in a real implementation, this would respond to input)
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
    
    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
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
        
        // Bottom wall (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // Reset ball position for simplicity
            ball.setX(BALL_START_X);
            ball.setY(BALL_START_Y);
            ball.setDx(BALL_DX);
            ball.setDy(BALL_DY);
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -PI/2 and PI/2
            
            // Adjust speed based on angle
            double speed = Math.sqrt(ball.getDx() * ball.getDx() + ball.getDy() * ball.getDy());
            ball.setDx(speed * Math.sin(angle));
            ball.setDy(-speed * Math.cos(angle));
            
            // Move ball above paddle to prevent immediate re-collision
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
                
                // Move ball away from brick to prevent multiple collisions
                if (ball.getX() < bricks[i].getX() || ball.getX() > bricks[i].getX() + bricks[i].getWidth()) {
                    ball.setDx(-ball.getDx());
                }
                break; // Only process one collision per frame
            }
        }
    }
}