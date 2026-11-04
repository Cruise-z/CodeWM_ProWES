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
    
    /** Number of bricks in the game */
    private static final int BRICK_COUNT = 10;
    
    /** Game width */
    private static final int GAME_WIDTH = 800;
    
    /** Game height */
    private static final int GAME_HEIGHT = 600;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        this.bricks = new Brick[BRICK_COUNT];
        
        // Initialize bricks
        for (int i = 0; i < BRICK_COUNT; i++) {
            bricks[i] = new Brick(100 + i * 60, 100);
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
     * Updates the game state.
     * This method should be called each frame to update all game objects.
     */
    public void update() {
        // Update paddle position
        paddle.move();
        
        // Update ball position
        ball.move();
        
        // Check for collisions
        checkCollisions();
    }
    
    /**
     * Checks for collisions between the ball and other game objects.
     */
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
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounceY();
                // Remove the brick from the array
                bricks[i] = null;
                break;
            }
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position or end game
            ball.reset();
        }
    }
}