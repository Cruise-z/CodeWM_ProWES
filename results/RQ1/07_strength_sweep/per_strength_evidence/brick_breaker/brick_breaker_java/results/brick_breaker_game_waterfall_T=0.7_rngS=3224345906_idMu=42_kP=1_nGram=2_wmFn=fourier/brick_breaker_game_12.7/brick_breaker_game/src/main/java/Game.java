/**
 * Game class manages the overall game state and logic for the Brick Breaker game.
 * It coordinates between the paddle, ball, and bricks to handle game mechanics.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that need to be broken. */
    private Brick[] bricks;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Gap between bricks. */
    private static final int BRICK_GAP = 5;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /** Constructor initializes the game components. */
    public Game() {
        this.paddle = new Paddle(WINDOW_WIDTH / 2, WINDOW_HEIGHT - 50);
        this.ball = new Ball(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 2, BALL_RADIUS, BALL_SPEED);
        
        // Initialize bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int startX = BRICK_GAP;
        int startY = 50;
        
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int index = row * BRICK_COLS + col;
                this.bricks[index] = new Brick(
                    startX + col * (BRICK_WIDTH + BRICK_GAP),
                    startY + row * (BRICK_HEIGHT + BRICK_GAP),
                    BRICK_WIDTH,
                    BRICK_HEIGHT
                );
            }
        }
    }
    
    /**
     * Starts the game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to initialize the state
        update();
    }
    
    /**
     * Updates the game state by moving objects and checking for collisions.
     */
    public void update() {
        // Move the paddle (assuming it's controlled externally or via input)
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check ball collision with walls
        if (ball.getX() - ball.getRadius() <= 0 || 
            ball.getX() + ball.getRadius() >= WINDOW_WIDTH) {
            ball.bounceX();
        }
        
        if (ball.getY() - ball.getRadius() <= 0) {
            ball.bounceY();
        }
        
        // Check ball collision with paddle
        if (isColliding(ball, paddle)) {
            ball.bounceY();
        }
        
        // Check ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && isColliding(ball, bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null;
                ball.bounceY();
                break;
            }
        }
        
        // Check if ball went below the paddle (game over condition)
        if (ball.getY() - ball.getRadius() > WINDOW_HEIGHT) {
            // Reset ball position
            ball.setX(WINDOW_WIDTH / 2);
            ball.setY(WINDOW_HEIGHT / 2);
            ball.setDx(BALL_SPEED);
            ball.setDy(-BALL_SPEED);
        }
    }
    
    /**
     * Checks if two game objects are colliding.
     *
     * @param obj1 First game object
     * @param obj2 Second game object
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        // Simple circle-rectangle collision detection
        double closestX = Math.max(obj2.getX(), Math.min(obj1.getX(), obj2.getX() + obj2.getWidth()));
        double closestY = Math.max(obj2.getY(), Math.min(obj1.getY(), obj2.getY() + obj2.getHeight()));
        
        double distanceX = obj1.getX() - closestX;
        double distanceY = obj1.getY() - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (obj1.getRadius() * obj1.getRadius());
    }
}