/**
 * Game class represents the main game logic for Brick Breaker.
 * This class manages the game state, updates game elements, and handles game flow.
 */
public class Game {
    /** The paddle in the game */
    private Paddle paddle;
    
    /** The ball in the game */
    private Ball ball;
    
    /** Array of bricks in the game */
    private Brick[] bricks;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 60;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Gap between bricks */
    private static final int BRICK_GAP = 5;
    
    /** Initial x position of the first brick */
    private static final int BRICK_START_X = 50;
    
    /** Initial y position of the first brick */
    private static final int BRICK_START_Y = 50;
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Default speed of the ball */
    private static final int BALL_SPEED = 5;
    
    /** Default speed of the paddle */
    private static final int PADDLE_SPEED = 10;

    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50, 100, 10);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, 10);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }

    /**
     * Initializes the bricks in the game.
     */
    private void initializeBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = BRICK_START_X + col * (BRICK_WIDTH + BRICK_GAP);
                int y = BRICK_START_Y + row * (BRICK_HEIGHT + BRICK_GAP);
                bricks[row * BRICK_COLS + col] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    /**
     * Starts the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just call update once
        update();
    }

    /**
     * Updates the game state.
     * This method handles the game logic including paddle movement,
     * ball movement, collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing off walls
        handleWallCollisions();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
        
        // Handle ball collision with bricks
        handleBrickCollisions();
    }

    /**
     * Handles collisions with walls.
     */
    private void handleWallCollisions() {
        // Left wall collision
        if (ball.getX() <= 0) {
            ball.setDX(-ball.getDX());
        }
        
        // Right wall collision
        if (ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.setDX(-ball.getDX());
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.setDY(-ball.getDY());
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() >= WINDOW_HEIGHT - ball.getSize()) {
            // Reset ball position for demo purposes
            ball.setX(WINDOW_WIDTH / 2);
            ball.setY(WINDOW_HEIGHT / 2);
            ball.setDX(BALL_SPEED);
            ball.setDY(BALL_SPEED);
        }
    }

    /**
     * Handles collision between ball and paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where ball hits paddle
            int paddleCenter = paddle.getX() + paddle.getWidth() / 2;
            int ballCenter = ball.getX() + ball.getSize() / 2;
            int diff = ballCenter - paddleCenter;
            
            // Adjust ball direction based on where it hits the paddle
            ball.setDY(-Math.abs(ball.getDY()));
            ball.setDX(diff / 10); // Adjust horizontal speed based on hit position
        }
    }

    /**
     * Handles collision between ball and bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Change ball direction
                ball.setDY(-ball.getDY());
                
                // Break out of loop to avoid multiple collisions in one frame
                break;
            }
        }
    }
}