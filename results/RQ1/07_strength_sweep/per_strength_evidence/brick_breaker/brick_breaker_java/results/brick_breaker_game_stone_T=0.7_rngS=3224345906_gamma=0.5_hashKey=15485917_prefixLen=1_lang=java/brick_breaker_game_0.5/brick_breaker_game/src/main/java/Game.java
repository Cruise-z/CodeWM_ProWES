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
    private static final int BRICK_WIDTH = (GAME_WIDTH - (BRICK_COLS + 1) * BRICK_SPACING) / BRICK_COLS;
    
    /** Initial speed of the ball */
    private static final double BALL_INITIAL_SPEED = 5.0;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30, 100, 20);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, 10, BALL_INITIAL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
        
        // Game is not running initially
        this.isRunning = false;
    }
    
    /**
     * Initializes the bricks in the game.
     * Creates a grid of bricks at the top of the game area.
     */
    private void initializeBricks() {
        int brickY = 50;
        for (int row = 0; row < BRICK_ROWS; row++) {
            int brickX = BRICK_SPACING;
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game loop.
     * This method sets up the game state and begins the main game loop.
     */
    public void start() {
        isRunning = true;
        System.out.println("Game started");
        
        // Simple game loop - in a real implementation this would be more sophisticated
        while (isRunning) {
            update();
            
            try {
                // Small delay to control game speed
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state.
     * This includes updating positions of game objects and checking for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions
        checkCollisions();
        
        // Check win condition
        checkWinCondition();
    }
    
    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Adjust ball angle based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setAngle(hitPosition - 0.5); // Adjust angle based on hit position
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
        
        // Check if ball falls below the screen
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position
            ball.reset(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
     * Ends the game if all bricks are gone.
     */
    private void checkWinCondition() {
        boolean allDestroyed = true;
        for (Brick brick : bricks) {
            if (brick != null) {
                allDestroyed = false;
                break;
            }
        }
        
        if (allDestroyed) {
            System.out.println("You Win!");
            isRunning = false;
        }
    }
}