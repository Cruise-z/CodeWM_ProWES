/**
 * Game class represents the main game logic for Brick Breaker.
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

    /**
     * Constructor to initialize the game objects.
     */
    public Game() {
        // Initialize the paddle at the bottom center
        this.paddle = new Paddle(GAME_WIDTH / 2 - 50, GAME_HEIGHT - 30, 100, 20);
        
        // Initialize the ball at the center
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, 10);
        
        // Initialize bricks in a grid pattern
        this.bricks = new Brick[10];
        int brickWidth = 75;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        for (int i = 0; i < bricks.length; i++) {
            bricks[i] = new Brick(startX + (i % 5) * (brickWidth + 10), 
                                  startY + (i / 5) * (brickHeight + 10), 
                                  brickWidth, 
                                  brickHeight);
        }
    }

    /**
     * Starts the game loop.
     * This method initializes the game and begins the main game loop.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to demonstrate functionality
        update();
    }

    /**
     * Updates the game state.
     * This method updates all game objects and checks for collisions.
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
                bricks[i] = null;
                ball.bounce("y");
                break;
            }
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.getY() > GAME_HEIGHT) {
            System.out.println("Game Over!");
        }
    }
}