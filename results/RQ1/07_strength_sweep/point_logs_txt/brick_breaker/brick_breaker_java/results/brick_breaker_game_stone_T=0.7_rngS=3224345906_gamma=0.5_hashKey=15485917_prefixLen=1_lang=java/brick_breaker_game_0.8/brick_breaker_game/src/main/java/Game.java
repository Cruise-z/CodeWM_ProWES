/**
 * Game class represents the main game logic for Brick Breaker.
 * This class manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle in the game */
    private Paddle paddle;
    
    /** The ball in the game */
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
    
    /**
     * Constructor for the Game class.
     * Initializes the paddle, ball, and bricks.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30, 100, 10);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, 5, 5);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        initializeBricks();
    }
    
    /**
     * Initializes the bricks in the game.
     * Creates bricks in a grid pattern at the top of the screen.
     */
    private void initializeBricks() {
        int startX = BRICK_SPACING;
        int startY = BRICK_SPACING;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = startX + col * (BRICK_WIDTH + BRICK_SPACING);
                int brickY = startY + row * (BRICK_HEIGHT + BRICK_SPACING);
                
                // Create brick with different colors based on row
                String color = getColorForRow(row);
                bricks[row * BRICK_COLS + col] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT, color);
            }
        }
    }
    
    /**
     * Determines the color of a brick based on its row.
     * 
     * @param row The row number of the brick
     * @return The color of the brick
     */
    private String getColorForRow(int row) {
        switch (row) {
            case 0: return "red";
            case 1: return "orange";
            case 2: return "yellow";
            case 3: return "green";
            case 4: return "blue";
            default: return "white";
        }
    }
    
    /**
     * Starts the game loop.
     * This method runs the main game loop until the game ends.
     */
    public void start() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of the paddle, ball, and checks for collisions.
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
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= GAME_HEIGHT - ball.getSize()) {
            // In a real implementation, this would end the game
            // For now, we'll just bounce the ball back up
            ball.setDY(-ball.getDY());
        }
    }
    
    /**
     * Checks for collisions between the ball and the bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
    }
    
    /**
     * Checks for collision between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() + ball.getSize()/2 - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Set new velocity based on angle
            double speed = Math.sqrt(ball.getDX() * ball.getDX() + ball.getDY() * ball.getDY());
            ball.setDX(speed * Math.sin(angle));
            ball.setDY(-speed * Math.cos(angle));
        }
    }
}