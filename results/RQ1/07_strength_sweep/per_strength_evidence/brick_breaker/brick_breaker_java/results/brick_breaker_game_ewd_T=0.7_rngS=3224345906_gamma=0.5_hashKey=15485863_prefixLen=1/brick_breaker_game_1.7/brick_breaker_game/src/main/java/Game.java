/**
 * Game class that manages the core game logic and state.
 * This class coordinates the paddle, ball, and bricks during gameplay.
 */
public class Game {
    /** The paddle object controlled by the player. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
    private Ball ball;
    
    /** Array of bricks that the player needs to destroy. */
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
     * Starts the game by initializing the game state and entering the main loop.
     * This method sets up the initial game conditions and begins the update cycle.
     */
    public void start() {
        // Initialize game state
        initializeGame();
        
        // Enter main game loop
        while (true) {
            update();
        }
    }

    /**
     * Updates the game state for each frame.
     * This includes moving the paddle, ball, checking collisions, and updating bricks.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions and bouncing
        ball.bounce();
        
        // Check for brick destruction
        for (Brick brick : bricks) {
            brick.destroy();
        }
    }

    /**
     * Initializes the game state.
     * Sets up the initial positions and properties of game objects.
     */
    private void initializeGame() {
        // Set initial paddle position
        paddle.setPosition(400, 550);
        
        // Set initial ball position
        ball.setPosition(400, 300);
        
        // Set initial ball velocity
        ball.setVelocity(2, -2);
        
        // Initialize bricks positions
        int brickWidth = 75;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        
        for (int i = 0; i < bricks.length; i++) {
            int x = startX + (i % 10) * (brickWidth + 5);
            int y = startY + (i / 10) * (brickHeight + 5);
            bricks[i].setPosition(x, y);
        }
    }
}