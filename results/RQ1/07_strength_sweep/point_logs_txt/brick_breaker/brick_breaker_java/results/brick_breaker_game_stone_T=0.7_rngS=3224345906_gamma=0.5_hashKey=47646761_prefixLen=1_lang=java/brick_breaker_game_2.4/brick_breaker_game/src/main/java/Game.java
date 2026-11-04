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
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        initializeBricks();
        paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, INITIAL_BALL_SPEED);
    }
    
    /** Initialize the bricks in the game */
    private void initializeBricks() {
        bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int startX = (WINDOW_WIDTH - (BRICKS_PER_ROW * (BRICK_WIDTH + BRICK_SPACING) - BRICK_SPACING)) / 2;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[index] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /** Start the game loop */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /** Update the game state */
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
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Bounce off paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Adjust ball angle based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setAngle(hitPosition - 0.5); // -0.5 to 0.5 range
        }
        
        // Ball falls below paddle (game over condition)
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position
            ball.reset(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        }
    }
    
    /** Check for collisions with bricks */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                
                // Check if all bricks are destroyed
                boolean allDestroyed = true;
                for (Brick brick : bricks) {
                    if (brick != null) {
                        allDestroyed = false;
                        break;
                    }
                }
                
                if (allDestroyed) {
                    // Restart level or win condition
                    initializeBricks();
                }
                break; // Only one collision at a time for simplicity
            }
        }
    }
}