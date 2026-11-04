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
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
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
    
    /** Width of the paddle */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 15;
    
    /** Initial x position of the paddle */
    private static final int PADDLE_START_X = (WINDOW_WIDTH - PADDLE_WIDTH) / 2;
    
    /** Initial y position of the paddle */
    private static final int PADDLE_START_Y = WINDOW_HEIGHT - 50;

    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        initializeBricks();
        paddle = new Paddle(PADDLE_START_X, PADDLE_START_Y, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(BALL_START_X, BALL_START_Y, BALL_RADIUS, BALL_DX, BALL_DY);
    }

    /**
     * Initialize the bricks array with appropriate positions.
     */
    private void initializeBricks() {
        bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int startX = BRICK_SPACING;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickIndex = row * BRICK_COLS + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    /**
     * Start the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just update once
        update();
    }

    /**
     * Update the game state.
     * This method handles the game logic including ball movement,
     * collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions with walls
        checkWallCollisions();
        
        // Check for collisions with paddle
        checkPaddleCollision();
        
        // Check for collisions with bricks
        checkBrickCollisions();
        
        // Check if ball is out of bounds
        if (ball.getY() > WINDOW_HEIGHT) {
            // Game over condition - reset or end game
            System.out.println("Game Over!");
        }
    }
    
    /**
     * Check for collisions with the walls.
     */
    private void checkWallCollisions() {
        // Left wall
        if (ball.getX() - ball.getRadius() <= 0) {
            ball.setDx(-ball.getDx());
            ball.setX(ball.getRadius()); // Prevent sticking to wall
        }
        
        // Right wall
        if (ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.setDx(-ball.getDx());
            ball.setX(WINDOW_WIDTH - ball.getRadius()); // Prevent sticking to wall
        }
        
        // Top wall
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.setDy(-ball.getDy());
            ball.setY(ball.getRadius()); // Prevent sticking to wall
        }
    }
    
    /**
     * Check for collision with the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where ball hits paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -PI/2 and PI/2
            
            // Adjust ball speed slightly
            double speed = Math.sqrt(ball.getDx() * ball.getDx() + ball.getDy() * ball.getDy());
            
            // Set new direction
            ball.setDx(speed * Math.sin(angle));
            ball.setDy(-speed * Math.cos(angle));
            
            // Move ball above paddle to prevent multiple collisions
            ball.setY(paddle.getY() - ball.getRadius());
        }
    }
    
    /**
     * Check for collisions with bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball direction
                ball.setDy(-ball.getDy());
                
                // Move ball away from brick to prevent multiple collisions
                if (ball.getX() < bricks[i].getX() || ball.getX() > bricks[i].getX() + bricks[i].getWidth()) {
                    ball.setDx(-ball.getDx());
                }
                break; // Only handle one collision per frame
            }
        }
    }
}