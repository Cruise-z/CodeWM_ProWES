/**
 * Game class manages the core game logic, state transitions, and result computation.
 * It coordinates between the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks to be broken by the ball. */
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
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = (GAME_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30, 100, 10);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, 5, 5);
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                
                // Assign different colors to different rows
                Brick.Color color;
                switch (row % 5) {
                    case 0: color = Brick.Color.RED; break;
                    case 1: color = Brick.Color.ORANGE; break;
                    case 2: color = Brick.Color.YELLOW; break;
                    case 3: color = Brick.Color.GREEN; break;
                    case 4: color = Brick.Color.BLUE; break;
                    default: color = Brick.Color.RED; break;
                }
                
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT, color);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method currently does nothing but can be extended for future implementations.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we just initialize the components
    }
    
    /**
     * Updates the game state.
     * This method updates positions of game objects and handles collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball collision with walls
        handleWallCollision();
        
        // Handle ball collision with bricks
        handleBrickCollision();
        
        // Handle ball collision with paddle
        handlePaddleCollision();
        
        // Check if ball is out of bounds
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position when it goes below the screen
            ball.reset(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        }
    }
    
    /**
     * Handles collision between the ball and walls.
     */
    private void handleWallCollision() {
        // Left and right wall collision
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.bounceHorizontal();
        }
        
        // Top wall collision
        if (ball.getY() <= 0) {
            ball.bounceVertical();
        }
    }
    
    /**
     * Handles collision between the ball and bricks.
     */
    private void handleBrickCollision() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceVertical();
                break;
            }
        }
    }
    
    /**
     * Handles collision between the ball and paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
            
            // Adjust the angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = (hitPosition - 0.5) * Math.PI / 3; // -30 to 30 degrees
            
            // Update the ball's direction based on the hit position
            ball.setDirection(Math.sin(angle), -Math.cos(angle));
        }
    }
    
    /**
     * Gets the paddle object.
     *
     * @return the paddle
     */
    public Paddle getPaddle() {
        return paddle;
    }
    
    /**
     * Gets the ball object.
     *
     * @return the ball
     */
    public Ball getBall() {
        return ball;
    }
    
    /**
     * Gets the bricks array.
     *
     * @return the bricks array
     */
    public Brick[] getBricks() {
        return bricks;
    }
}