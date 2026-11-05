/**
 * Game class represents the main game logic for the Brick Breaker game.
 * It manages the game state, including the paddle, ball, and bricks.
 */
public class Game {
    /** The paddle object that the player controls. */
    private Paddle paddle;
    
    /** The ball object that bounces around the screen. */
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
    
    /** Gap between bricks. */
    private static final int BRICK_GAP = 5;
    
    /** Width of each brick. */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick. */
    private static final int BRICK_HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final int INITIAL_BALL_SPEED = 3;
    
    /**
     * Constructor for the Game class.
     * Initializes the game objects and sets up the initial game state.
     */
    public Game() {
        // Initialize the paddle
        this.paddle = new Paddle(GAME_WIDTH / 2, GAME_HEIGHT - 50);
        
        // Initialize the ball
        this.ball = new Ball(GAME_WIDTH / 2, GAME_HEIGHT / 2, INITIAL_BALL_SPEED);
        
        // Initialize the bricks
        this.bricks = new Brick[BRICK_ROWS * BRICK_COLS];
        int brickX = BRICK_GAP;
        int brickY = 50;
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                this.bricks[i * BRICK_COLS + j] = new Brick(
                    brickX, 
                    brickY, 
                    BRICK_WIDTH, 
                    BRICK_HEIGHT
                );
                brickX += BRICK_WIDTH + BRICK_GAP;
            }
            brickX = BRICK_GAP;
            brickY += BRICK_HEIGHT + BRICK_GAP;
        }
    }
    
    /**
     * Starts the game by initializing the game state and beginning the update loop.
     */
    public void start() {
        // In a full implementation, this would start a game loop
        // For now, we'll just call update once to initialize the state
        update();
    }
    
    /**
     * Updates the game state.
     * This method handles all the game logic updates including paddle movement,
     * ball movement, collision detection, and brick destruction.
     */
    public void update() {
        // Update the paddle position (in a real implementation, this would be based on input)
        paddle.move();
        
        // Update the ball position
        ball.move();
        
        // Check for collisions between ball and walls
        checkWallCollisions();
        
        // Check for collisions between ball and bricks
        checkBrickCollisions();
        
        // Check for collisions between ball and paddle
        checkPaddleCollision();
    }
    
    /**
     * Checks for collisions between the ball and the walls.
     */
    private void checkWallCollisions() {
        // Check left and right walls
        if (ball.getX() - BALL_RADIUS <= 0 || ball.getX() + BALL_RADIUS >= GAME_WIDTH) {
            ball.bounce("horizontal");
        }
        
        // Check top wall
        if (ball.getY() - BALL_RADIUS <= 0) {
            ball.bounce("vertical");
        }
        
        // Check bottom wall (game over condition)
        if (ball.getY() + BALL_RADIUS >= GAME_HEIGHT) {
            // In a full implementation, this would reset the ball or end the game
        }
    }
    
    /**
     * Checks for collisions between the ball and bricks.
     */
    private void checkBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && bricks[i].isDestroyed() == false) {
                if (ball.intersects(bricks[i])) {
                    bricks[i].destroy();
                    ball.bounce("vertical");
                    // In a full implementation, we might want to add scoring here
                }
            }
        }
    }
    
    /**
     * Checks for collisions between the ball and the paddle.
     */
    private void checkPaddleCollision() {
        if (ball.intersects(paddle)) {
            ball.bounce("vertical");
            // In a full implementation, we might adjust the bounce angle based on where the ball hits the paddle
        }
    }
}