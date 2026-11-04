/**
 * Game class orchestrates the overall game state and manages the interaction
 * between the snake, food, map, and score components.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map representing the playing field */
    private Map map;
    
    /** The score tracking component */
    private Score score;
    
    /** Flag indicating if the game is currently running */
    private boolean isRunning;
    
    /**
     * Default constructor initializes all game components.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        isRunning = true;
        // Initialize the game state
        snake.reset();
        food.generate(map);
        update();
    }
    
    /**
     * Updates the game state including snake movement, collision detection,
     * food consumption, and score updates.
     */
    public void update() {
        if (!isRunning) {
            return;
        }
        
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            isRunning = false;
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.consume();
            food.generate(map);
            score.update();
        }
    }
}