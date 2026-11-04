/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, updates game objects, and handles game flow.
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
    
    /** Gap between bricks */
    private static final int BRICK_GAP = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final int INITIAL_BALL_SPEED = 3;
    
    /** Default constructor for Game class */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Sets up the position and color for each brick.
     */
    private void initializeBricks() {
        int startX = BRICK_GAP;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_GAP);
                int y = startY + row * (BRICK_HEIGHT + BRICK_GAP);
                
                // Create a brick at the calculated position
                this.bricks[index] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game and begins the main game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of game objects and checks for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions with walls
        checkWallCollisions();
        
        // Check for ball collisions with bricks
        checkBrickCollisions();
        
        // Check for ball collisions with paddle
        checkPaddleCollision();
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     * Reverses the ball's direction if it hits a wall.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() - BALL_RADIUS <= 0 || ball.getX() + BALL_RADIUS >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        
        // Check top wall
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.bounceY();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() + BALL_RADIUS >= WINDOW_HEIGHT) {
            // Reset ball position for demo purposes
            ball.resetPosition(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     * Destroys bricks that are hit by the ball.
     */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (brick != null && ball.intersects(brick)) {
                brick.destroy();
                ball.bounceY();
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     * Reverses the ball's vertical direction if it hits the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
    }
}