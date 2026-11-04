/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks that the player needs to destroy. */
    private Brick[] bricks;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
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
    
    /** Constructor for the Game class. Initializes game objects. */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /** Initialize the bricks at the top of the game area. */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickIndex = row * BRICK_COLS + col;
                bricks[brickIndex] = new Brick(
                    startX + col * (BRICK_WIDTH + BRICK_SPACING),
                    startY + row * (BRICK_HEIGHT + BRICK_SPACING),
                    BRICK_WIDTH,
                    BRICK_HEIGHT
                );
            }
        }
    }
    
    /** Start the game loop. */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just call update once to show initial state
        update();
    }
    
    /** Update the game state. This method would typically be called in a game loop. */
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
    
    /** Handle collisions with the game walls. */
    private void handleWallCollisions() {
        // Left and right wall collisions
        if (ball.getX() - BALL_RADIUS <= 0 || ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.bounceX();
        }
        
        // Top wall collision
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.bounceY();
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() + BALL_RADIUS >= GAME_HEIGHT) {
            // Reset ball position for demo purposes
            ball.setX(GAME_WIDTH / 2);
            ball.setY(GAME_HEIGHT / 2);
            ball.setVelocityX(INITIAL_BALL_SPEED);
            ball.setVelocityY(INITIAL_BALL_SPEED);
        }
    }
    
    /** Handle collision with the paddle. */
    private void handlePaddleCollision() {
        if (ball.getY() + BALL_RADIUS >= paddle.getY() - paddle.getHeight() / 2 &&
            ball.getY() - BALL_RADIUS <= paddle.getY() + paddle.getHeight() / 2 &&
            ball.getX() >= paddle.getX() - paddle.getWidth() / 2 &&
            ball.getX() <= paddle.getX() + paddle.getWidth() / 2) {
            
            ball.bounceY();
            
            // Add some angle based on where the ball hits the paddle
            double relativeIntersectX = (paddle.getX() - ball.getX()) / (paddle.getWidth() / 2);
            ball.setVelocityX(-relativeIntersectX * INITIAL_BALL_SPEED);
        }
    }
    
    /** Handle collisions with bricks. */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && 
                ball.getY() - BALL_RADIUS <= bricks[i].getY() + bricks[i].getHeight() &&
                ball.getY() + BALL_RADIUS >= bricks[i].getY() &&
                ball.getX() >= bricks[i].getX() &&
                ball.getX() <= bricks[i].getX() + bricks[i].getWidth()) {
                
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball direction
                ball.bounceY();
                break;
            }
        }
    }
}