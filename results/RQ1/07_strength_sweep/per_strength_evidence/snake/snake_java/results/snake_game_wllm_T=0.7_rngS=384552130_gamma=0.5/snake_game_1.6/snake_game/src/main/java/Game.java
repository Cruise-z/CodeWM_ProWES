/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including initialization, updating game state,
 * and rendering the game.
 */
public class Game {
    // Game entities
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;
    
    // Game constants
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int GAME_WIDTH = 20;
    private static final int GAME_HEIGHT = 20;
    
    /**
     * Constructor for the Game class.
     * Initializes game entities with default values.
     */
    public Game() {
        // Initialize game entities
        this.snake = new Snake(INITIAL_SNAKE_LENGTH, GAME_WIDTH, GAME_HEIGHT);
        this.food = new Food(GAME_WIDTH, GAME_HEIGHT);
        this.map = new Map(GAME_WIDTH, GAME_HEIGHT);
        this.score = new Score();
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        // Initialize the game state
        initializeGameState();
        
        // Start the game loop
        runGameLoop();
    }
    
    /**
     * Initializes the game state including snake position and food placement.
     */
    private void initializeGameState() {
        // Place initial food
        food.generate(snake.getSnakeBody());
        
        // Initialize snake direction (moving right by default)
        snake.setDirection(Direction.RIGHT);
    }
    
    /**
     * Runs the main game loop which updates the game state and checks for collisions.
     */
    private void runGameLoop() {
        // In a real implementation, this would contain a loop with timing control
        // For now, we'll simulate a single update cycle
        
        // Update snake position
        snake.move();
        
        // Check if snake ate food
        if (isSnakeEatingFood()) {
            // Grow snake
            snake.grow();
            
            // Generate new food
            food.generate(snake.getSnakeBody());
            
            // Update score
            score.update(10); // Add 10 points for eating food
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHeadPosition(), snake.getSnakeBody())) {
            // Handle game over (in a full implementation, this would end the game)
            System.out.println("Game Over! Snake collided with itself.");
        }
    }
    
    /**
     * Checks if the snake's head is at the same position as the food.
     *
     * @return true if snake is eating food, false otherwise
     */
    private boolean isSnakeEatingFood() {
        return snake.getHeadPosition().equals(food.getPosition());
    }
}