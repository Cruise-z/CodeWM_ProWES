/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, updates game objects, and handles game flow.
 */
public class Game {
    
    /** The paddle in the game */
    private Paddle paddle;
    
    /** The ball in the game */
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
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Vertical spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Horizontal spacing between bricks */
    private static final int BRICK_HORIZONTAL_SPACING = 5;
    
    /** Initial x position of the paddle */
    private static final int PADDLE_START_X = 350;
    
    /** Initial y position of the paddle */
    private static final int PADDLE_START_Y = 550;
    
    /** Initial x position of the ball */
    private static final int BALL_START_X = 400;
    
    /** Initial y position of the ball */
    private static final int BALL_START_Y = 300;
    
    /** Initial x velocity of the ball */
    private static final int BALL_INITIAL_DX = 3;
    
    /** Initial y velocity of the ball */
    private static final int BALL_INITIAL_DY = -3;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        // Initialize paddle
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y);
        
        // Initialize ball
        this.ball = new Ball(BALL_START_X, BALL_START_Y, BALL_INITIAL_DX, BALL_INITIAL_DY);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Sets up their positions and creates instances.
     */
    private void initializeBricks() {
        int startX = BRICK_HORIZONTAL_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[index] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * In a real implementation, this would typically start a game loop or timer.
     */
    public void start() {
        // In a real game, this would start the game loop
        // For now, we just initialize and update once
        update();
    }
    
    /**
     * Updates the game state.
     * Moves the paddle, ball, and checks for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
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
        // Check left wall
        if (ball.getX() <= 0) {
            ball.setDx(-ball.getDx());
        }
        
        // Check right wall
        if (ball.getX() >= WINDOW_WIDTH - ball.getWidth()) {
            ball.setDx(-ball.getDx());
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.setDy(-ball.getDy());
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= WINDOW_HEIGHT) {
            // For simplicity, we'll just reset the ball position
            // In a real game, this would end the game
            ball.setX(BALL_START_X);
            ball.setY(BALL_START_Y);
            ball.setDx(BALL_INITIAL_DX);
            ball.setDy(BALL_INITIAL_DY);
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Reverse vertical direction when hitting the paddle
            ball.setDy(-ball.getDy());
            
            // Adjust horizontal speed based on where the ball hits the paddle
            int paddleCenter = paddle.getX() + paddle.getWidth() / 2;
            int ballCenter = ball.getX() + ball.getWidth() / 2;
            int diff = ballCenter - paddleCenter;
            
            // Change the horizontal velocity depending on where it hits the paddle
            // The further from center, the more extreme the angle
            ball.setDx(diff / 5);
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
                
                // Reverse ball direction
                ball.setDy(-ball.getDy());
                break; // Only process one collision at a time
            }
        }
    }
}