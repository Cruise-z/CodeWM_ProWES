/**
 * Game class that manages the game state and logic.
 * This class coordinates the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;
    
    /** Number of bricks in the array. */
    private static final int BRICK_COUNT = 10;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
    /** Default constructor initializes game objects. */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        this.bricks = new Brick[BRICK_COUNT];
        
        // Initialize bricks
        for (int i = 0; i < BRICK_COUNT; i++) {
            bricks[i] = new Brick(100 + (i % 5) * 150, 50 + (i / 5) * 50);
        }
    }
    
    /**
     * Starts the game by initializing the game state and entering the main loop.
     */
    public void start() {
        // In a real implementation, this would start the game loop
        // For now, we'll just simulate a basic game state
        System.out.println("Game started");
        update();
    }
    
    /**
     * Updates the game state by moving objects and checking for collisions.
     */
    public void update() {
        // Move the paddle (in a real implementation, this would be controlled by input)
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounce(true); // Horizontal bounce
        }
        if (ball.getY() <= 0) {
            ball.bounce(false); // Vertical bounce
        }
        
        // Check for ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce(false); // Vertical bounce off paddle
        }
        
        // Check for ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                bricks[i] = null; // Mark brick as destroyed
                ball.bounce(false); // Vertical bounce off brick
                break; // Only one brick can be hit per frame
            }
        }
        
        // Check win condition (all bricks destroyed)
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
        
        System.out.println("Game updated");
    }
}