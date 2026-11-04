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

    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks */
    private static final int BRICK_COLS = 10;
    
    /** Default width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Default height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Default paddle width */
    private static final int PADDLE_WIDTH = 100;
    
    /** Default paddle height */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Default ball radius */
    private static final int BALL_RADIUS = 10;
    
    /** Default brick width */
    private static final int BRICK_WIDTH = 75;
    
    /** Default brick height */
    private static final int BRICK_HEIGHT = 20;
    
    /** Default brick padding */
    private static final int BRICK_PADDING = 5;
    
    /** Default brick offset top */
    private static final int BRICK_OFFSET_TOP = 60;
    
    /** Default brick offset left */
    private static final int BRICK_OFFSET_LEFT = 30;
    
    /** Game state flag */
    private boolean isRunning;

    /**
     * Constructor for Game class.
     * Initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - PADDLE_WIDTH / 2, 
                                WINDOW_HEIGHT - 30, 
                                PADDLE_WIDTH, 
                                PADDLE_HEIGHT);
        this.ball = new Ball(WINDOW_WIDTH / 2, 
                            WINDOW_HEIGHT - 50, 
                            BALL_RADIUS);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        this.isRunning = false;
        initializeBricks();
    }

    /**
     * Initialize the bricks in the game.
     * Creates a grid of bricks at the top of the screen.
     */
    private void initializeBricks() {
        int brickX, brickY;
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                brickX = BRICK_OFFSET_LEFT + j * (BRICK_WIDTH + BRICK_PADDING);
                brickY = BRICK_OFFSET_TOP + i * (BRICK_HEIGHT + BRICK_PADDING);
                this.bricks[i * BRICK_COLS + j] = new Brick(brickX, brickY, 
                                                           BRICK_WIDTH, 
                                                           BRICK_HEIGHT);
            }
        }
    }

    /**
     * Start the game.
     * Initializes the game state and begins the game loop.
     */
    public void start() {
        this.isRunning = true;
        // In a real implementation, this would start a game loop
        // For now, we just set the running flag
    }

    /**
     * Update the game state.
     * This method is called each frame to update positions and handle collisions.
     */
    public void update() {
        if (!isRunning) {
            return;
        }
        
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Handle ball collision with walls
        handleWallCollision();
        
        // Handle ball collision with bricks
        handleBrickCollision();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
    }

    /**
     * Handle collision between ball and walls.
     */
    private void handleWallCollision() {
        // Left wall collision
        if (ball.getX() - ball.getRadius() <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(ball.getRadius()); // Prevent sticking to wall
        }
        
        // Right wall collision
        if (ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.setDX(-ball.getDX());
            ball.setX(WINDOW_WIDTH - ball.getRadius()); // Prevent sticking to wall
        }
        
        // Top wall collision
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.setDY(-ball.getDY());
            ball.setY(ball.getRadius()); // Prevent sticking to wall
        }
        
        // Bottom wall collision (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // Reset ball position for simplicity
            ball.setX(WINDOW_WIDTH / 2);
            ball.setY(WINDOW_HEIGHT - 50);
            ball.setDX(2); // Reset speed
            ball.setDY(-2);
        }
    }

    /**
     * Handle collision between ball and bricks.
     */
    private void handleBrickCollision() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].isDestroyed()) {
                continue;
            }
            
            if (ball.intersects(bricks[i])) {
                ball.bounce();
                bricks[i].destroy();
                break; // Only one brick can be hit per frame
            }
        }
    }

    /**
     * Handle collision between ball and paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where ball hits paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Adjust the ball's direction based on where it hits the paddle
            ball.setDX(3 * Math.sin(angle));
            ball.setDY(-3 * Math.cos(angle));
            
            // Move ball above paddle to prevent sticking
            ball.setY(paddle.getY() - ball.getRadius());
        }
    }

    /**
     * Getter for the paddle.
     * @return the paddle object
     */
    public Paddle getPaddle() {
        return paddle;
    }

    /**
     * Getter for the ball.
     * @return the ball object
     */
    public Ball getBall() {
        return ball;
    }

    /**
     * Getter for the bricks array.
     * @return the array of bricks
     */
    public Brick[] getBricks() {
        return bricks;
    }

    /**
     * Check if the game is currently running.
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}