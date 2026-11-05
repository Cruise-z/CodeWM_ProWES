/**
 * Game class that manages the core game logic and state transitions.
 * This class coordinates the paddle, ball, and bricks to create the gameplay experience.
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
     * This method sets up the initial conditions and begins the game execution.
     */
    public void start() {
        // Initialize game state
        initializeGameState();
        
        // Start the game loop
        gameLoop();
    }

    /**
     * Initializes the game state with default positions and properties.
     * This method sets up the initial configuration for all game elements.
     */
    private void initializeGameState() {
        // Position the paddle at the bottom center
        paddle.setPosition(400, 550);
        
        // Position the ball at the center
        ball.setPosition(400, 300);
        
        // Set initial ball velocity
        ball.setVelocity(2, -2);
        
        // Position bricks in a grid pattern
        int brickWidth = 75;
        int brickHeight = 20;
        int startX = 50;
        int startY = 50;
        int horizontalSpacing = 10;
        int verticalSpacing = 10;
        
        for (int i = 0; i < bricks.length; i++) {
            int row = i / 5;
            int col = i % 5;
            int x = startX + col * (brickWidth + horizontalSpacing);
            int y = startY + row * (brickHeight + verticalSpacing);
            bricks[i].setPosition(x, y);
        }
    }

    /**
     * Main game loop that updates game state and renders the game.
     * This method continuously updates the positions of game objects and checks for collisions.
     */
    private void gameLoop() {
        // In a real implementation, this would contain a loop that continues until game over
        // For now, we'll just call update once to demonstrate the functionality
        
        update();
    }

    /**
     * Updates the game state by moving objects and checking for collisions.
     * This method handles the core game logic including movement and collision detection.
     */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Check for ball collisions with walls
        checkWallCollisions();
        
        // Check for ball collisions with bricks
        checkBrickCollisions();
        
        // Check for ball collisions with paddle
        checkPaddleCollision();
    }

    /**
     * Checks for collisions between the ball and the game walls.
     * This method reverses the ball's direction when it hits a wall.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.reverseXVelocity();
        }
        
        // Check top wall
        if (ball.getY() <= 0) {
            ball.reverseYVelocity();
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() >= 600) {
            // In a full implementation, this would trigger game over logic
            System.out.println("Game Over!");
        }
    }

    /**
     * Checks for collisions between the ball and bricks.
     * This method destroys bricks when hit by the ball.
     */
    private void checkBrickCollisions() {
        for (Brick brick : bricks) {
            if (!brick.isDestroyed() && ball.collidesWith(brick)) {
                brick.destroy();
                ball.reverseYVelocity();
                break; // Only process one collision per frame for simplicity
            }
        }
    }

    /**
     * Checks for collision between the ball and the paddle.
     * This method bounces the ball off the paddle when they collide.
     */
    private void checkPaddleCollision() {
        if (ball.collidesWith(paddle)) {
            ball.reverseYVelocity();
            
            // Add some angle variation based on where the ball hits the paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double newAngle = (hitPosition - 0.5) * 2; // Range from -1 to 1
            
            // Update ball velocity with new angle
            ball.setVelocity(newAngle * 3, -Math.abs(ball.getVelocityY()));
        }
    }
}