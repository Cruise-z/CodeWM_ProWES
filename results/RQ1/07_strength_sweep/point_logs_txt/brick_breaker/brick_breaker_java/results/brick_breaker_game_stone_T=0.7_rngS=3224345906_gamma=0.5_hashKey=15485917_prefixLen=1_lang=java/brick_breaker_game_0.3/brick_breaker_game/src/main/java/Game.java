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
    
    /** Constructor to initialize the game components */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30, 100, 20);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, 10, BALL_INITIAL_SPEED, BALL_INITIAL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /** Initialize the bricks in the game */
    private void initializeBricks() {
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /** Start the game by initializing and running the game loop */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /** Update the game state including paddle, ball, and bricks */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing
        handleBallBouncing();
        
        // Check for brick collisions
        checkBrickCollisions();
    }
    
    /** Handle ball bouncing off walls and paddle */
    private void handleBallBouncing() {
        // Bounce off left and right walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.setDX(-ball.getDX());
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.setDY(-ball.getDY());
        }
        
        // Bounce off paddle
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() + ball.getSize()/2 - paddle.getX()) / paddle.getWidth();
            double bounceAngle = hitPosition * Math.PI/2 - Math.PI/4; // -45° to 45°
            
            // Set new direction
            ball.setDX(BALL_INITIAL_SPEED * Math.sin(bounceAngle));
            ball.setDY(-BALL_INITIAL_SPEED * Math.cos(bounceAngle));
        }
        
        // Ball falls below the screen (game over condition)
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position
            ball.setX(GAME_WIDTH / 2);
            ball.setY(GAME_HEIGHT / 2);
            ball.setDX(BALL_INITIAL_SPEED);
            ball.setDY(-BALL_INITIAL_SPEED);
        }
    }
    
    /** Check for collisions with bricks and destroy them if hit */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball's vertical direction
                ball.setDY(-ball.getDY());
                
                // Break out of loop since only one collision per frame is handled
                break;
            }
        }
    }
}