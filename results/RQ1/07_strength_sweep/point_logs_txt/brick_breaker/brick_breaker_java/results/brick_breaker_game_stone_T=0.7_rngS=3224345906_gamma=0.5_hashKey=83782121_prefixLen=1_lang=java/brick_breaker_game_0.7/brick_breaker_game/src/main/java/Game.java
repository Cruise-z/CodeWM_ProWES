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
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        
        // Initialize bricks
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in a grid pattern at the top of the game area.
     */
    private void initializeBricks() {
        int startX = (GAME_WIDTH - (BRICKS_PER_ROW * (BRICK_WIDTH + BRICK_SPACING))) / 2;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int brickIndex = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * This method would typically contain the main game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just initialize everything
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles the core game logic such as ball movement,
     * collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions with walls
        checkWallCollisions();
        
        // Check for collisions with bricks
        checkBrickCollisions();
        
        // Check for collisions with paddle
        checkPaddleCollision();
        
        // Check if ball is out of bounds
        if (ball.getY() > GAME_HEIGHT) {
            // Game over logic would go here
        }
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Left wall
        if (ball.getX() - BALL_RADIUS <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(BALL_RADIUS); // Prevent sticking to wall
        }
        
        // Right wall
        if (ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.setDX(-ball.getDX());
            ball.setX(GAME_WIDTH - BALL_RADIUS); // Prevent sticking to wall
        }
        
        // Top wall
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.setDY(-ball.getDY());
            ball.setY(BALL_RADIUS); // Prevent sticking to wall
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.setDY(-ball.getDY()); // Reverse vertical direction
                
                // Remove the brick from the array
                bricks[i] = null;
                
                // Check if all bricks are destroyed
                boolean allDestroyed = true;
                for (Brick brick : bricks) {
                    if (brick != null) {
                        allDestroyed = false;
                        break;
                    }
                }
                
                if (allDestroyed) {
                    // Win condition - reset level or show win message
                }
                break; // Only process one collision per frame
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where ball hits paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Set new direction based on angle
            ball.setDX(Math.sin(angle) * INITIAL_BALL_SPEED);
            ball.setDY(-Math.abs(Math.cos(angle) * INITIAL_BALL_SPEED)); // Always upward
            
            // Move ball above paddle to prevent sticking
            ball.setY(paddle.getY() - BALL_RADIUS);
        }
    }
}