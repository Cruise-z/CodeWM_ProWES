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
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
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
    private static final int BALL_START_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball */
    private static final int BALL_START_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball */
    private static final double BALL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball */
    private static final double BALL_DY = -BALL_SPEED;
    
    /** Initial x position of the paddle */
    private static final int PADDLE_START_X = WINDOW_WIDTH / 2 - 50;
    
    /** Initial y position of the paddle */
    private static final int PADDLE_START_Y = WINDOW_HEIGHT - 50;
    
    /** Width of the paddle */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor for the Game class.
     * Initializes game objects and sets up the initial game state.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, 
                                PADDLE_WIDTH, PADDLE_HEIGHT, PADDLE_SPEED);
        
        // Initialize the ball
        this.ball = new Ball(BALL_START_X, BALL_START_Y, 
                            BALL_RADIUS, BALL_DX, BALL_DY);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Sets up the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, 
                                                               BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop,
     * but for simplicity here we just update once.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just update once to show initial state
        update();
    }
    
    /**
     * Updates the game state.
     * This method updates positions of all game objects and checks for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check ball collision with walls
        checkWallCollision();
        
        // Check ball collision with paddle
        checkPaddleCollision();
        
        // Check ball collision with bricks
        checkBrickCollision();
    }
    
    /**
     * Checks for collision between the ball and the walls.
     * Reverses ball direction when hitting walls.
     */
    private void checkWallCollision() {
        // Check left and right walls
        if (ball.getX() - ball.getRadius() <= 0 || 
            ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.reverseX();
        }
        
        // Check top wall
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.reverseY();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // In a real game, this would trigger game over
            System.out.println("Game Over!");
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     * Reverses ball direction when hitting the paddle.
     */
    private void checkPaddleCollision() {
        // Simple collision detection
        if (ball.getY() + ball.getRadius() >= paddle.getY() &&
            ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight() &&
            ball.getX() >= paddle.getX() &&
            ball.getX() <= paddle.getX() + paddle.getWidth()) {
            
            // Reverse Y direction to bounce off paddle
            ball.reverseY();
            
            // Add some angle based on where ball hits paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double newAngle = (hitPosition - 0.5) * Math.PI / 2; // -45 to 45 degrees
            
            // Update ball velocity based on angle
            double speed = Math.sqrt(ball.getDx() * ball.getDx() + ball.getDy() * ball.getDy());
            ball.setDx(speed * Math.sin(newAngle));
            ball.setDy(-speed * Math.cos(newAngle));
        }
    }
    
    /**
     * Checks for collision between the ball and bricks.
     * Destroys bricks that are hit by the ball.
     */
    private void checkBrickCollision() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && 
                ball.getX() + ball.getRadius() >= bricks[i].getX() &&
                ball.getX() - ball.getRadius() <= bricks[i].getX() + bricks[i].getWidth() &&
                ball.getY() + ball.getRadius() >= bricks[i].getY() &&
                ball.getY() - ball.getRadius() <= bricks[i].getY() + bricks[i].getHeight()) {
                
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball direction
                ball.reverseY();
                
                // Break out of loop since only one brick can be hit per frame
                break;
            }
        }
    }
}