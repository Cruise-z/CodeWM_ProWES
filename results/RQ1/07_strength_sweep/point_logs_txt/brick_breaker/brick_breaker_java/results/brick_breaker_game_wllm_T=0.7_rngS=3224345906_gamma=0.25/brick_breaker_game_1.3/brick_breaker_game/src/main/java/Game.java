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
     * Constructor for the Game class.
     * Initializes the game objects including paddle, ball, and bricks.
     */
    public Game() {
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2);
        this.bricks = new Brick[BRICK_COUNT];
        
        // Initialize bricks
        for (int i = 0; i < BRICK_COUNT; i++) {
            this.bricks[i] = new Brick(100 + (i % 5) * 150, 100 + (i / 5) * 50);
        }
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game and begins the update cycle.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Updates the game state.
     * This method updates the positions of game objects and checks for collisions.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= GAME_WIDTH) {
            ball.bounce("x");
        }
        if (ball.getY() <= 0) {
            ball.bounce("y");
        }
        
        // Check for ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce("y");
        }
        
        // Check for ball collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounce("y");
                bricks[i] = null; // Remove the destroyed brick
                break;
            }
        }
        
        // Check if all bricks are destroyed
        boolean allDestroyed = true;
        for (Brick brick : bricks) {
            if (brick != null) {
                allDestroyed = false;
                break;
            }
        }
        
        if (allDestroyed) {
            System.out.println("Congratulations! You won the game!");
        }
    }
}