/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, updates game objects, and handles game events.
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
    
    /** Gap between bricks */
    private static final int BRICK_GAP = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        initializeBricks();
    }
    
    /** Initialize the bricks in the game */
    private void initializeBricks() {
        int startX = BRICK_GAP;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICKS_PER_ROW; col++) {
                int index = row * BRICKS_PER_ROW + col;
                int x = startX + col * (BRICK_WIDTH + BRICK_GAP);
                int y = startY + row * (BRICK_HEIGHT + BRICK_GAP);
                this.bricks[index] = new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT);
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
        
        // Check for collisions
        checkCollisions();
    }
    
    /** Check for collisions between the ball and other game objects */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Add some angle based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setAngle(hitPosition - 0.5); // Adjust angle based on hit position
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
        
        // Check if ball is out of bounds (bottom of screen)
        if (ball.getY() > WINDOW_HEIGHT) {
            // Reset ball position for demo purposes
            ball.reset(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2);
        }
    }
}