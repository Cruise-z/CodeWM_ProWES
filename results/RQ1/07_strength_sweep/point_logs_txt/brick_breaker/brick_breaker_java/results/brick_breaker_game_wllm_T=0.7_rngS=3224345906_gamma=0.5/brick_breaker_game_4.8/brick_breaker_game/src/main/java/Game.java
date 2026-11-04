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
    private static final double INITIAL_BALL_SPEED = 4.0;
    
    /** Constructor to initialize the game components. */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /** Initializes the bricks at their starting positions. */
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
    
    /** Starts the game loop. */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we just call update once to show initial state
        update();
    }
    
    /** Updates the game state. This method would be called in the game loop. */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing off walls
        handleWallCollisions();
        
        // Handle ball collision with bricks
        handleBrickCollisions();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
    }
    
    /** Handles collisions between the ball and walls. */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() - BALL_RADIUS <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(BALL_RADIUS); // Prevent sticking to the wall
        }
        
        // Right wall collision
        if (ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.setDX(-ball.getDX());
            ball.setX(GAME_WIDTH - BALL_RADIUS); // Prevent sticking to the wall
        }
        
        // Top wall collision
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.setDY(-ball.getDY());
            ball.setY(BALL_RADIUS); // Prevent sticking to the wall
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() + BALL_RADIUS >= GAME_HEIGHT) {
            // Reset ball position for demo purposes
            ball.setX(GAME_WIDTH / 2);
            ball.setY(GAME_HEIGHT / 2);
            ball.setDX(INITIAL_BALL_SPEED);
            ball.setDY(INITIAL_BALL_SPEED);
        }
    }
    
    /** Handles collisions between the ball and bricks. */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.collidesWith(bricks[i])) {
                // Remove the destroyed brick
                bricks[i] = null;
                
                // Change ball direction
                ball.setDY(-ball.getDY());
                
                // Break out of the loop since only one collision per frame
                break;
            }
        }
    }
    
    /** Handles collision between the ball and the paddle. */
    private void handlePaddleCollision() {
        if (ball.collidesWith(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double relativeIntersectX = (paddle.getX() + paddle.getWidth()/2) - ball.getX();
            double normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth()/2);
            double bounceAngle = normalizedRelativeIntersectionX * Math.PI/4; // Max 45 degrees
            
            // Adjust ball direction based on bounce angle
            ball.setDX(-Math.sin(bounceAngle) * INITIAL_BALL_SPEED);
            ball.setDY(-Math.cos(bounceAngle) * INITIAL_BALL_SPEED);
            
            // Make sure ball moves upward after hitting the paddle
            if (ball.getDY() > 0) {
                ball.setDY(-ball.getDY());
            }
            
            // Prevent the ball from getting stuck in the paddle
            ball.setY(paddle.getY() - BALL_RADIUS);
        }
    }
}