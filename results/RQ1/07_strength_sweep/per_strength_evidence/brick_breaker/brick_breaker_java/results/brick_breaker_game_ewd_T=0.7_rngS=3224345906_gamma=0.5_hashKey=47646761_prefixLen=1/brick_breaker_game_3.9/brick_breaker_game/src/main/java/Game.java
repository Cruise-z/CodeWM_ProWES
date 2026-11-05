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
    
    /**
     * Constructor for the Game class.
     * Initializes game objects including paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Sets up the bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = (WINDOW_WIDTH - (BRICKS_PER_ROW * (BRICK_WIDTH + BRICK_SPACING) - BRICK_SPACING)) / 2;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int brickIndex = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int y = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                this.bricks[brickIndex] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game by initiating the game loop.
     * In a real implementation, this would start a continuous game loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just print a message
        System.out.println("Game started");
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles game logic such as moving objects,
     * checking collisions, and updating the display.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        checkWallCollision();
        
        // Check for ball collision with paddle
        checkPaddleCollision();
        
        // Check for ball collision with bricks
        checkBrickCollision();
        
        // Print game status
        System.out.println("Paddle position: (" + paddle.getX() + ", " + paddle.getY() + ")");
        System.out.println("Ball position: (" + ball.getX() + ", " + ball.getY() + ")");
        System.out.println("Ball velocity: (" + ball.getVelocityX() + ", " + ball.getVelocityY() + ")");
    }
    
    /**
     * Checks for collision between the ball and the walls.
     * Reverses the ball's direction when it hits a wall.
     */
    private void checkWallCollision() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.setVelocityX(-ball.getVelocityX());
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.setVelocityY(-ball.getVelocityY());
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= WINDOW_HEIGHT - ball.getSize()) {
            System.out.println("Game Over!");
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     * Reverses the ball's vertical direction when it hits the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() + ball.getSize()/2.0 - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Adjust speed based on angle
            double speed = Math.sqrt(ball.getVelocityX() * ball.getVelocityX() + 
                                   ball.getVelocityY() * ball.getVelocityY());
            
            // Set new velocity
            ball.setVelocityX(speed * Math.sin(angle));
            ball.setVelocityY(-speed * Math.cos(angle));
        }
    }
    
    /**
     * Checks for collision between the ball and bricks.
     * Destroys bricks when hit by the ball.
     */
    private void checkBrickCollision() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball's vertical direction
                ball.setVelocityY(-ball.getVelocityY());
                
                // Check if all bricks are destroyed
                boolean allDestroyed = true;
                for (Brick brick : bricks) {
                    if (brick != null) {
                        allDestroyed = false;
                        break;
                    }
                }
                
                if (allDestroyed) {
                    System.out.println("Congratulations! You Win!");
                }
                break; // Only one collision per frame
            }
        }
    }
}