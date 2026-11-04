/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle including initialization, updates, and rendering.
 */
public class Game {
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;
    
    /**
     * Initializes the game components and starts the game loop.
     */
    public void start() {
        // Initialize game components
        snake = new Snake();
        food = new Food();
        map = new Map();
        score = new Score();
        
        // Generate initial food position
        food.generate(map);
        
        // Main game loop
        while (true) {
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by moving the snake, checking collisions,
     * handling food consumption, and updating the score.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            // Handle game over condition
            System.out.println("Game Over! Final Score: " + score.getScore());
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update();
            
            // Generate new food
            food.generate(map);
        }
    }
}