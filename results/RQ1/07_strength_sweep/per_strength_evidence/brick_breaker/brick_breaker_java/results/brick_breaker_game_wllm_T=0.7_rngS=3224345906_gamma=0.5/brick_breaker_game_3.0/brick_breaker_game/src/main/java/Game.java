/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of rows of bricks. */
    private static final int BRICK_ROWS = 5;
    
    /** Number of columns of bricks. */
    private static final int BRICK_COLS = 10;
    
    /** Spacing between bricks. */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor for the Game class. Initializes game objects. */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        initializeBricks();
    }
    
    /** Initializes the array of bricks at the top of the game area. */
    private void initializeBricks() {
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_SPACING;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks[i * BRICK_COLS + j] = new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT);
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /** Starts the game loop. In a real implementation, this would start a timer or game loop. */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we just print a message indicating the game has started
        System.out.println("Game started!");
    }
    
    /** Updates the game state. This method would typically be called in a game loop. */
    public void update() {
        // Update paddle position (in a real implementation, this would be based on input)
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for collisions
        checkCollisions();
    }
    
    /** Checks for collisions between the ball and other game objects. */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
            // Adjust ball direction based on where it hits the paddle
            double relativeIntersectX = (paddle.getX() + paddle.getWidth()/2) - ball.getX();
            double normalizedRelativeIntersectionX = relativeIntersectX / (paddle.getWidth()/2);
            double bounceAngle = normalizedRelativeIntersectionX * Math.PI/4; // Max 45 degree angle
            
            // Change ball direction based on where it hits the paddle
            ball.setVelocityX(-Math.sin(bounceAngle) * INITIAL_BALL_SPEED);
            ball.setVelocityY(-Math.cos(bounceAngle) * INITIAL_BALL_SPEED);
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
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position for demo purposes
            ball.resetPosition(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        }
    }
}