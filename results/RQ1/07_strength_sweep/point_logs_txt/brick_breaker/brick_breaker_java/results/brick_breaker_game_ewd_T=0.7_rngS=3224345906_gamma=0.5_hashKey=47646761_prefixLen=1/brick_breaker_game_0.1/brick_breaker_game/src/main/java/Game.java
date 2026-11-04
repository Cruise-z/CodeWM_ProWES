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

    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern at the top of the screen.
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
     * Updates the game state including paddle, ball, and brick positions.
     * This method should be called regularly to update the game simulation.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for collisions between ball and bricks
        checkBrickCollisions();
        
        // Check for collisions between ball and walls
        checkWallCollisions();
        
        // Check for collisions between ball and paddle
        checkPaddleCollision();
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (brick != null && ball.intersects(brick)) {
                brick.destroy();
                ball.bounce();
            }
        }
    }
    
    /**
     * Checks for collisions between the ball and walls.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getWidth()) {
            ball.bounceHorizontal();
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounceVertical();
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }
    }
}