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
    private static final int INITIAL_BALL_X = GAME_WIDTH / 2;
    
    /** Initial y position of the ball */
    private static final int INITIAL_BALL_Y = GAME_HEIGHT / 2;
    
    /** Initial x velocity of the ball */
    private static final double INITIAL_BALL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball */
    private static final double INITIAL_BALL_DY = -BALL_SPEED;
    
    /** Initial x position of the paddle */
    private static final int INITIAL_PADDLE_X = GAME_WIDTH / 2 - 50;
    
    /** Initial y position of the paddle */
    private static final int INITIAL_PADDLE_Y = GAME_HEIGHT - 50;
    
    /** Width of the paddle */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 10;
    
    /**
     * Constructor for Game class.
     * Initializes game objects and sets up the initial game state.
     */
    public Game() {
        // Initialize paddle
        this.paddle = new Paddle(INITIAL_PADDLE_X, INITIAL_PADDLE_Y, 
                                PADDLE_WIDTH, PADDLE_HEIGHT);
        
        // Initialize ball
        this.ball = new Ball(INITIAL_BALL_X, INITIAL_BALL_Y, 
                            BALL_RADIUS, INITIAL_BALL_DX, INITIAL_BALL_DY);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Creates bricks arranged in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, 
                                                          BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically be called once to begin the game.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just perform an initial update
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating positions of game objects and checking for collisions.
     */
    public void update() {
        // Update paddle position (assuming it's controlled elsewhere)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for ball collisions
        checkBallCollisions();
        
        // Check for brick collisions
        checkBrickCollisions();
    }
    
    /**
     * Checks for collisions between the ball and the paddle.
     */
    private void checkBallCollisions() {
        // Check if ball hits the paddle
        if (ball.intersects(paddle)) {
            // Reverse ball's vertical direction
            ball.bounceY();
            
            // Adjust horizontal direction based on where the ball hit the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double newDx = (hitPosition - 0.5) * 2 * BALL_SPEED;
            ball.setDx(newDx);
        }
        
        // Check if ball hits the walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounceX();
        }
        
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check if ball falls below the screen (game over condition)
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position
            ball.reset(INITIAL_BALL_X, INITIAL_BALL_Y, 
                      INITIAL_BALL_DX, INITIAL_BALL_DY);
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
                
                // Bounce the ball
                ball.bounceY();
                
                // Check if all bricks are destroyed
                if (areAllBricksDestroyed()) {
                    // Reset bricks for next level or end game
                    initializeBricks();
                }
                break;
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
     *
     * @return true if all bricks are destroyed, false otherwise
     */
    private boolean areAllBricksDestroyed() {
        for (Brick brick : bricks) {
            if (brick != null) {
                return false;
            }
        }
        return true;
    }
}