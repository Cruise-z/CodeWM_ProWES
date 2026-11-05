/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, updates game objects, and handles game events.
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
    
    /** Number of bricks per row */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Initial speed of the ball */
    private static final double BALL_INITIAL_SPEED = 3.0;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_INITIAL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                bricks[index] = new Brick(
                    startX + col * (BRICK_WIDTH + BRICK_SPACING),
                    startY + row * (BRICK_HEIGHT + BRICK_SPACING),
                    BRICK_WIDTH,
                    BRICK_HEIGHT
                );
            }
        }
    }
    
    /**
     * Starts the game by initializing the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the game logic such as moving objects,
     * checking collisions, and updating game state.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions with walls
        checkWallCollisions();
        
        // Check for collisions with bricks
        checkBrickCollisions();
        
        // Check for collisions with paddle
        checkPaddleCollision();
        
        // Check if ball is out of bounds
        if (ball.getY() > WINDOW_HEIGHT) {
            // Game over logic would go here
        }
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Left wall collision
        if (ball.getX() - ball.getRadius() <= 0) {
            ball.setDX(-ball.getDX());
        }
        
        // Right wall collision
        if (ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.setDX(-ball.getDX());
        }
        
        // Top wall collision
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.setDY(-ball.getDY());
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.setDY(-ball.getDY());
                bricks[i] = null; // Mark brick as destroyed
                break;
            }
        }
    }
    
    /**
     * Checks for collisions between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where ball hits paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = (hitPosition - 0.5) * Math.PI / 2; // -45° to 45°
            
            // Set new direction based on hit position
            ball.setDX(Math.sin(angle) * BALL_INITIAL_SPEED);
            ball.setDY(-Math.abs(Math.cos(angle) * BALL_INITIAL_SPEED));
        }
    }
}