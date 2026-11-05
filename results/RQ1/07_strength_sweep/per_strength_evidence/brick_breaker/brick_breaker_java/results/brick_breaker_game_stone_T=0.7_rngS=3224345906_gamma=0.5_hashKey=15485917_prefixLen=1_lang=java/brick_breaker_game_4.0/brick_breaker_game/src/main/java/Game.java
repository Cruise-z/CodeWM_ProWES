/**
 * Game class manages the core game logic, state transitions, and
 * interactions between game entities like Paddle, Ball, and Bricks.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the game area. */
    private Ball ball;
    
    /** Array of bricks to be broken by the ball. */
    private Brick[] bricks;
    
    /** Flag indicating if the game is currently running. */
    private boolean isRunning;
    
    /** Number of bricks remaining in the game. */
    private int bricksRemaining;

    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.paddle = new Paddle();
        this.ball = new Ball();
        this.bricks = new Brick[10]; // Initialize with 10 bricks
        this.isRunning = false;
        this.bricksRemaining = 0;
        
        // Initialize bricks
        initializeBricks();
    }

    /**
     * Initializes the bricks array with brick objects.
     */
    private void initializeBricks() {
        for (int i = 0; i < this.bricks.length; i++) {
            this.bricks[i] = new Brick();
        }
        this.bricksRemaining = this.bricks.length;
    }

    /**
     * Starts the game loop.
     */
    public void start() {
        this.isRunning = true;
        System.out.println("Game started!");
        
        // In a real implementation, this would contain the main game loop
        // with continuous updates and rendering
        while (this.isRunning) {
            update();
        }
    }

    /**
     * Updates the game state including paddle position, ball movement,
     * collision detection, and brick destruction.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for collisions and handle them
        checkCollisions();
        
        // Check if all bricks are destroyed
        if (bricksRemaining <= 0) {
            endGame(true); // Win condition
        }
    }

    /**
     * Checks for collisions between the ball and other game objects.
     */
    private void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.bounce(); // Horizontal bounce
        }
        if (ball.getY() <= 0) {
            ball.bounce(); // Vertical bounce
        }
        
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce();
        }
        
        // Check collision with bricks
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i].isVisible() && ball.intersects(bricks[i])) {
                bricks[i].destroy();
                ball.bounce();
                bricksRemaining--;
                break;
            }
        }
    }

    /**
     * Ends the game and prints the appropriate message.
     *
     * @param isWin true if the player won, false otherwise
     */
    private void endGame(boolean isWin) {
        this.isRunning = false;
        if (isWin) {
            System.out.println("Congratulations! You won!");
        } else {
            System.out.println("Game Over! Try again.");
        }
    }
}