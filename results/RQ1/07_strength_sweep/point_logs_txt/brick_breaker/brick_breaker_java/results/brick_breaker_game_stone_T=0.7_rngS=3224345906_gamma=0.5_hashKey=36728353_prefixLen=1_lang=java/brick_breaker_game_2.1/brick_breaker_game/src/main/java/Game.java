/**
 * Game class that manages the game state and logic.
 * This class contains the main game loop and coordinates all game elements.
 */
public class Game {
    
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of bricks per row. */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /** Initial x position of the ball. */
    private static final int BALL_START_X = WINDOW_WIDTH / 2;
    
    /** Initial y position of the ball. */
    private static final int BALL_START_Y = WINDOW_HEIGHT / 2;
    
    /** Initial x velocity of the ball. */
    private static final double BALL_INITIAL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball. */
    private static final double BALL_INITIAL_DY = -BALL_SPEED;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 15;
    
    /** Y position of the paddle. */
    private static final int PADDLE_Y = WINDOW_HEIGHT - 50;
    
    /**
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize paddle
        this.paddle = new Paddle(PADDLE_WIDTH, PADDLE_HEIGHT, 
                                WINDOW_WIDTH / 2 - PADDLE_WIDTH / 2, 
                                PADDLE_Y);
        
        // Initialize ball
        this.ball = new Ball(BALL_RADIUS, BALL_START_X, BALL_START_Y, 
                            BALL_INITIAL_DX, BALL_INITIAL_DY);
        
        // Initialize bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICKS_PER_ROW; j++) {
                this.bricks[i * BRICKS_PER_ROW + j] = new Brick(
                    BRICK_WIDTH, BRICK_HEIGHT, brickX, brickY);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game by initializing and running the game loop.
     */
    public void start() {
        // In a real implementation, this would start the actual game loop
        // For now, we just initialize the game state
        update();
    }
    
    /**
     * Updates the game state including paddle movement, ball movement,
     * collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing off walls
        handleWallCollisions();
        
        // Handle ball bouncing off paddle
        handlePaddleCollision();
        
        // Handle ball hitting bricks
        handleBrickCollisions();
        
        // Check if all bricks are destroyed
        checkWinCondition();
    }
    
    /**
     * Handles collisions between the ball and the walls.
     */
    private void handleWallCollisions() {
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
        
        // Bottom wall (game over condition)
        if (ball.getY() + ball.getRadius() >= WINDOW_HEIGHT) {
            // Reset ball position for simplicity
            ball.setX(BALL_START_X);
            ball.setY(BALL_START_Y);
            ball.setDx(BALL_INITIAL_DX);
            ball.setDy(BALL_INITIAL_DY);
        }
    }
    
    /**
     * Handles collision between the ball and the paddle.
     */
    private void handlePaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where ball hits paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // -90 to 90 degrees
            
            // Update ball direction
            ball.setDx(BALL_SPEED * Math.sin(angle));
            ball.setDy(-Math.abs(BALL_SPEED * Math.cos(angle)));
            
            // Ensure ball moves upward after paddle hit
            if (ball.getDy() > 0) {
                ball.setDy(-ball.getDy());
            }
            
            // Move ball above paddle to prevent multiple collisions
            ball.setY(paddle.getY() - ball.getRadius());
        }
    }
    
    /**
     * Handles collisions between the ball and bricks.
     */
    private void handleBrickCollisions() {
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
                } else {
                    ball.setDy(-ball.getDy());
                }
                break; // Only process one collision at a time
            }
        }
    }
    
    /**
     * Checks if all bricks have been destroyed.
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
            System.out.println("Congratulations! You won!");
        }
    }
}