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
    
    /** Width of the game area */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area */
    private static final int GAME_HEIGHT = 600;
    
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
    private static final int INITIAL_BALL_SPEED = 5;
    
    /** Default constructor for Game class */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        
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
     * This method should be called to begin the game.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just print a message
        System.out.println("Starting Brick Breaker game...");
    }
    
    /**
     * Updates the game state.
     * This method should be called every frame to update positions and check collisions.
     */
    public void update() {
        // Update the paddle position
        paddle.move();
        
        // Update the ball position
        ball.move();
        
        // Check for ball collision with walls
        checkWallCollisions();
        
        // Check for ball collision with bricks
        checkBrickCollisions();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
        
        // Check if ball is out of bounds (game over condition)
        if (ball.getY() > GAME_HEIGHT) {
            System.out.println("Game Over!");
        }
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Left wall collision
        if (ball.getX() - BALL_RADIUS <= 0) {
            ball.setDX(-ball.getDX());
            ball.setX(BALL_RADIUS); // Prevent sticking to wall
        }
        
        // Right wall collision
        if (ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.setDX(-ball.getDX());
            ball.setX(GAME_WIDTH - BALL_RADIUS); // Prevent sticking to wall
        }
        
        // Top wall collision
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
            if (bricks[i] != null && bricks[i].isDestroyed()) {
                continue;
            }
            
            // Simple collision detection
            if (ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                
                // Reverse ball direction
                ball.setDY(-ball.getDY());
                
                break; // Only handle one collision per frame
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Set new direction based on hit position
            ball.setDX(Math.sin(angle) * INITIAL_BALL_SPEED);
            ball.setDY(-Math.abs(Math.cos(angle) * INITIAL_BALL_SPEED));
            
            // Move ball above paddle to prevent sticking
            ball.setY(paddle.getY() - BALL_RADIUS);
        }
    }
}