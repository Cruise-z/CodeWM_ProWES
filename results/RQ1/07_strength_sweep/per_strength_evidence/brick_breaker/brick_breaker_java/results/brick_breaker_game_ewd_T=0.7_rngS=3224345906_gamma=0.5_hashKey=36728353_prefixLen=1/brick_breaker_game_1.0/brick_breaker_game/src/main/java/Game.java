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
    
    /** Constructor to initialize the game components */
    public Game() {
        initializeBricks();
        paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(BALL_START_X, BALL_START_Y, BALL_RADIUS, BALL_DX, BALL_DY);
    }
    
    /** Initialize the bricks in the game */
    private void initializeBricks() {
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_SPACING;
        int brickY = BRICK_SPACING;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks[i * BRICK_COLS + j] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /** Start the game by initializing and beginning the game loop */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just initialize everything
        update();
    }
    
    /** Update the game state */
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
    
    /** Handle collisions with walls */
    private void handleWallCollisions() {
        // Left and right wall collisions
        if (ball.getX() - ball.getRadius() <= 0 || 
            ball.getX() + ball.getRadius() >= GAME_WIDTH) {
            ball.bounce(true); // true for horizontal bounce
        }
        
        // Top wall collision
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.bounce(false); // false for vertical bounce
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() + ball.getRadius() >= GAME_HEIGHT) {
            // Reset ball position for simplicity
            ball.setX(GAME_WIDTH / 2);
            ball.setY(GAME_HEIGHT / 2);
            ball.setDx(BALL_DX);
            ball.setDy(BALL_DY);
        }
    }
    
    /** Handle collision with the paddle */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounce(false); // Vertical bounce when hitting paddle
            
            // Adjust ball direction based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double newAngle = (hitPosition - 0.5) * Math.PI / 3; // -30 to 30 degrees
            
            // Update ball velocity based on angle
            double speed = Math.sqrt(ball.getDx() * ball.getDx() + ball.getDy() * ball.getDy());
            ball.setDx(speed * Math.sin(newAngle));
            ball.setDy(-speed * Math.cos(newAngle));
        }
    }
    
    /** Handle collisions with bricks */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounce(true); // Horizontal bounce when hitting brick
                break;
            }
        }
    }
}