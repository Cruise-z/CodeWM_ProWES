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
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_GAP;
        int brickY = 50;
        
        for (int i = 0; i < bricks.length; i++) {
            if (i > 0 && i % BRICKS_PER_ROW == 0) {
                brickX = BRICK_GAP;
                brickY += BRICK_HEIGHT + BRICK_GAP;
            }
            
            this.bricks[i] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
            brickX += BRICK_WIDTH + BRICK_GAP;
        }
    }
    
    /**
     * Starts the game by initializing the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state including paddle, ball, and brick positions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions with walls
        ball.bounce();
        
        // Check for ball collisions with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.collidesWith(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounce();
                break;
            }
        }
        
        // Check for ball collisions with paddle
        if (ball.collidesWith(paddle)) {
            ball.bounce();
        }
    }
}