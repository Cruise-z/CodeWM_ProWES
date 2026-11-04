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
    
    /** Width of the game area */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area */
    private static final int GAME_HEIGHT = 600;
    
    /** Number of bricks per row */
    private static final int BRICKS_PER_ROW = 10;
    
    /** Number of rows of bricks */
    private static final int BRICK_ROWS = 5;
    
    /** Spacing between bricks */
    private static final int BRICK_SPACING = 5;
    
    /** Width of each brick */
    private static final int BRICK_WIDTH = 75;
    
    /** Height of each brick */
    private static final int BRICK_HEIGHT = 20;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /** Constructor to initialize the game components */
    public Game() {
        initializeBricks();
        initializePaddle();
        initializeBall();
    }
    
    /** Initialize the bricks in the game */
    private void initializeBricks() {
        bricks = new Brick[BRICKS_PER_ROW * BRICK_ROWS];
        int brickX = BRICK_SPACING;
        int brickY = BRICK_SPACING + 50; // Leave space at the top
        
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICKS_PER_ROW; j++) {
                bricks[i * BRICKS_PER_ROW + j] = new Brick(
                    brickX, 
                    brickY, 
                    BRICK_WIDTH, 
                    BRICK_HEIGHT
                );
                brickX += BRICK_WIDTH + BRICK_SPACING;
            }
            brickX = BRICK_SPACING;
            brickY += BRICK_HEIGHT + BRICK_SPACING;
        }
    }
    
    /** Initialize the paddle */
    private void initializePaddle() {
        paddle = new Paddle(
            GAME_WIDTH / 2 - 50, 
            GAME_HEIGHT - 50, 
            100, 
            10
        );
    }
    
    /** Initialize the ball */
    private void initializeBall() {
        ball = new Ball(
            GAME_WIDTH / 2, 
            GAME_HEIGHT / 2, 
            10, 
            INITIAL_BALL_SPEED
        );
    }
    
    /** Start the game loop */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just call update once to show initial state
        update();
    }
    
    /** Update the game state */
    public void update() {
        // Move the paddle
        paddle.move();
        
        // Move the ball
        ball.move();
        
        // Handle ball bouncing
        handleBallBouncing();
        
        // Check for brick collisions
        handleBrickCollisions();
    }
    
    /** Handle ball bouncing off walls and paddle */
    private void handleBallBouncing() {
        // Bounce off left wall
        if (ball.getX() <= 0) {
            ball.setDirectionX(-ball.getDirectionX());
        }
        
        // Bounce off right wall
        if (ball.getX() >= GAME_WIDTH - ball.getSize()) {
            ball.setDirectionX(-ball.getDirectionX());
        }
        
        // Bounce off top wall
        if (ball.getY() <= 0) {
            ball.setDirectionY(-ball.getDirectionY());
        }
        
        // Ball falls below the paddle (game over condition)
        if (ball.getY() > GAME_HEIGHT) {
            // Reset ball position
            ball.setX(GAME_WIDTH / 2);
            ball.setY(GAME_HEIGHT / 2);
            ball.setDirectionX(INITIAL_BALL_SPEED);
            ball.setDirectionY(-INITIAL_BALL_SPEED);
        }
        
        // Bounce off paddle
        if (ball.intersects(paddle)) {
            // Calculate bounce angle based on where ball hits paddle
            double hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            double angle = Math.PI * (hitPosition - 0.5); // Angle between -π/2 and π/2
            
            // Adjust speed based on angle
            double speed = Math.sqrt(ball.getDirectionX() * ball.getDirectionX() + 
                                   ball.getDirectionY() * ball.getDirectionY());
            
            ball.setDirectionX(speed * Math.sin(angle));
            ball.setDirectionY(-speed * Math.cos(angle));
        }
    }
    
    /** Handle collisions with bricks */
    private void handleBrickCollisions() {
        for (int i = 0; i < bricks.length; i++) {
            if (bricks[i] != null && ball.intersects(bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                bricks[i] = null;
                
                // Reverse ball direction
                ball.setDirectionY(-ball.getDirectionY());
                
                // Break out of loop to avoid multiple collisions in one frame
                break;
            }
        }
    }
}