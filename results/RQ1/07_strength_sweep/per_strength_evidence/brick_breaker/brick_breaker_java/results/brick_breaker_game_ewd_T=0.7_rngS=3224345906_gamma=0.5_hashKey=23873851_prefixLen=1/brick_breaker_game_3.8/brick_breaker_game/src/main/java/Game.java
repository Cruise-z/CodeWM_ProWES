/**
 * Game class represents the main game logic for Brick Breaker.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object in the game. */
    private Paddle paddle;
    
    /** The ball object in the game. */
    private Ball ball;
    
    /** Array of bricks in the game. */
    private Brick[] bricks;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 60;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Gap between bricks. */
    private static final int BRICK_GAP = 5;
    
    /** Initial x position of the first brick. */
    private static final int BRICK_START_X = 50;
    
    /** Initial y position of the first brick. */
    private static final int BRICK_START_Y = 50;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /**
     * Constructor for the Game class.
     * Initializes the paddle, ball, and bricks.
     */
    public Game() {
        // Initialize paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2 - 50, WINDOW_HEIGHT - 30);
        
        // Initialize ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int index = 0;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = BRICK_START_X + col * (BRICK_WIDTH + BRICK_GAP);
                int y = BRICK_START_Y + row * (BRICK_HEIGHT + BRICK_GAP);
                this.bricks[index++] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }
    
    /**
     * Starts the game loop.
     * In a real implementation, this would start a game loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we'll just initialize the game state
        update();
    }
    
    /**
     * Updates the game state.
     * This includes updating paddle position, ball position,
     * checking collisions, and checking for win/lose conditions.
     */
    public void update() {
        // Update paddle
        paddle.move();
        
        // Update ball
        ball.move();
        
        // Check ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH - ball.getSize()) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        
        // Check ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
        
        // Check win condition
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
        
        // Check lose condition (ball falls below paddle)
        if (ball.getY() > WINDOW_HEIGHT) {
            System.out.println("Game Over! Try again.");
        }
    }
}