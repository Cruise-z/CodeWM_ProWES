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
    
    /** Gap between bricks */
    private static final int BRICK_GAP = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /** Initialize the bricks in the game */
    private void initializeBricks() {
        int startX = BRICK_GAP;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_GAP);
                int y = startY + row * (BRICK_HEIGHT + BRICK_GAP);
                this.bricks[index] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Start the game loop.
     * This method would typically contain the main game loop,
     * but for simplicity we're just calling update once here.
     */
    public void start() {
        update();
    }
    
    /**
     * Update the game state.
     * This method updates the positions of game objects and checks for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        checkWallCollisions();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
    }
    
    /** Check for collisions with the walls */
    private void checkWallCollisions() {
        // Left wall
        if (ball.getX() - BALL_RADIUS <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(BALL_RADIUS); // Prevent sticking to the wall
        }
        
        // Right wall
        if (ball.getX() + BALL_RADIUS >= WINDOW_WIDTH) {
            ball.setDX(-ball.getDX());
            ball.setX(WINDOW_WIDTH - BALL_RADIUS); // Prevent sticking to the wall
        }
        
        // Top wall
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.setDY(-ball.getDY());
            ball.setY(BALL_RADIUS); // Prevent sticking to the wall
        }
        
        // Bottom wall (game over condition)
        if (ball.getY() + BALL_RADIUS >= WINDOW_HEIGHT) {
            // Reset ball position
            ball.setX(WINDOW_WIDTH / 2);
            ball.setY(WINDOW_HEIGHT / 2);
            ball.setDX(INITIAL_BALL_SPEED);
            ball.setDY(INITIAL_BALL_SPEED);
        }
    }
    
    /** Check for collisions with bricks */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.collidesWith(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball direction
                ball.setDY(-ball.getDY());
                
                // Break out of loop to avoid multiple collisions in one frame
                break;
            }
        }
    }
    
    /** Check for collision with the paddle */
    private void checkPaddleCollision() {
        if (ball.collidesWith(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Set new direction based on hit position
            ball.setDX(Math.sin(angle) * INITIAL_BALL_SPEED);
            ball.setDY(-Math.abs(Math.cos(angle) * INITIAL_BALL_SPEED));
            
            // Make sure ball moves upward after hitting the paddle
            if (ball.getDY() > 0) {
                ball.setDY(-ball.getDY());
            }
            
            // Position ball above paddle to prevent sticking
            ball.setY(paddle.getY() - BALL_RADIUS);
        }
    }
}