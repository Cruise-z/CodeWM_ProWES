/**
 * Game class that manages the game state and logic.
 * This class coordinates the paddle, ball, and bricks during gameplay.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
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
    private static final int INITIAL_BALL_SPEED = 3;
    
    /**
     * Constructor for the Game class.
     * Initializes the game components including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        initializeBricks();
    }
    
    /**
     * Initializes the array of bricks at the top of the screen.
     */
    private void initializeBricks() {
        bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICKS_PER_ROW; j++) {
                bricks[i * BRICKS_PER_ROW + j] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we'll just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the game logic such as ball movement,
     * collision detection, and updating the positions of game objects.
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
     * Handles collisions with the walls.
     */
    private void handleWallCollisions() {
        // Bounce off left and right walls
        if (ball.getX() - BALL_RADIUS <= 0 || ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.bounceX();
        }
        
        // Bounce off top wall
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.bounceY();
        }
        
        // Ball falls below the screen (game over condition)
        if (ball.getY() + BALL_RADIUS > GAME_HEIGHT) {
            // Reset ball position or end game
            ball.resetPosition();
        }
    }
    
    /**
     * Handles collision with the paddle.
     */
    private void handlePaddleCollision() {
        // Simple collision detection with paddle
        if (ball.getY() + BALL_RADIUS >= paddle.getY() - paddle.getHeight() / 2 &&
            ball.getY() - BALL_RADIUS <= paddle.getY() + paddle.getHeight() / 2 &&
            ball.getX() >= paddle.getX() - paddle.getWidth() / 2 &&
            ball.getX() <= paddle.getX() + paddle.getWidth() / 2) {
            
            // Bounce the ball up
            ball.bounceY();
            
            // Adjust ball's horizontal speed based on where it hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / (paddle.getWidth() / 2);
            ball.setSpeedX((float)(hitPosition * INITIAL_BALL_SPEED));
        }
    }
    
    /**
     * Handles collisions with bricks.
     */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && 
                ball.getX() + BALL_RADIUS >= bricks[i].getX() &&
                ball.getX() - BALL_RADIUS <= bricks[i].getX() + bricks[i].getWidth() &&
                ball.getY() + BALL_RADIUS >= bricks[i].getY() &&
                ball.getY() - BALL_RADIUS <= bricks[i].getY() + bricks[i].getHeight()) {
                
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Bounce the ball
                ball.bounceY();
                
                // Break out of loop since only one brick can be hit at a time
                break;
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
            // Win condition - reset bricks or show win message
            initializeBricks();
        }
    }
}