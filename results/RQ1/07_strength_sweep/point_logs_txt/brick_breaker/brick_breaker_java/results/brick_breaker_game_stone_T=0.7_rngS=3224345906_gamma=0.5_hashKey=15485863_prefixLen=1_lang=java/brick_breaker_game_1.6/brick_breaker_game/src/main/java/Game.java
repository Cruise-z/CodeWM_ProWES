/**
 * Game class that manages the core game logic and state.
 * This class coordinates the paddle, ball, and bricks during gameplay.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to break. */
    private Brick[] bricks;

    /**
     * Default constructor for the Game class.
     * Initializes the game components with default values.
     */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[10]; // Initialize array with 10 bricks
        
        // Initialize each brick in the array
        for (int i = 0; i < bricks.length; i++) {
            bricks[i] = new Brick();
        }
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial positions and starts the main game execution.
     */
    public void start() {
        // Initialize game objects
        paddle.setPosition(400, 550); // Example initial position
        ball.setPosition(400, 300);   // Example initial position
        ball.setVelocity(2, -2);      // Example initial velocity
        
        // Initialize bricks in a grid pattern
        int brickWidth = 75;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        int padding = 10;
        
        for (int i = 0; i < bricks.length; i++) {
            int x = startX + (i % 5) * (brickWidth + padding);
            int y = startY + (i / 5) * (brickHeight + padding);
            bricks[i].setPosition(x, y);
        }
        
        // Start the game loop
        update();
    }

    /**
     * Updates the game state for each frame.
     * This includes updating positions, checking collisions, and rendering.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions
        checkBallCollisions();
        
        // Check for brick collisions
        checkBrickCollisions();
        
        // Check if game is over
        checkGameOver();
    }
    
    /**
     * Checks for collisions between the ball and the paddle.
     * If collision occurs, the ball bounces off the paddle.
     */
    private void checkBallCollisions() {
        // Simple collision detection with paddle
        if (ball.getY() + ball.getRadius() >= paddle.getY() && 
            ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight() &&
            ball.getX() + ball.getRadius() >= paddle.getX() && 
            ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth()) {
            
            ball.bounce();
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     * If a collision occurs, the brick is destroyed and ball bounces.
     */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) {
                // Simple rectangular collision detection
                if (ball.getX() + ball.getRadius() >= brick.getX() &&
                    ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth() &&
                    ball.getY() + ball.getRadius() >= brick.getY() &&
                    ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight()) {
                    
                    brick.destroy();
                    ball.bounce();
                    break; // Only destroy one brick per update cycle
                }
            }
        }
    }
    
    /**
     * Checks if the game is over (either all bricks destroyed or ball falls).
     * In this simplified implementation, we just simulate a game loop.
     */
    private void checkGameOver() {
        // Simple check: if all bricks are destroyed
        boolean allDestroyed = true;
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) {
                allDestroyed = false;
                break;
            }
        }
        
        if (allDestroyed) {
            System.out.println("Congratulations! You won!");
        }
    }
}