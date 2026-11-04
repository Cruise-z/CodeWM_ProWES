/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private Position position;
    
    // Game boundaries
    private int gameWidth;
    private int gameHeight;
    
    /**
     * Constructor for the Food class.
     * Initializes the food with game boundaries.
     *
     * @param width  The width of the game map
     * @param height The height of the game map
     */
    public Food(int width, int height) {
        this.gameWidth = width;
        this.gameHeight = height;
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position that doesn't overlap with the snake.
     *
     * @param snakeBody The current positions of the snake body
     */
    public void generate(java.util.List<Position> snakeBody) {
        java.util.Random random = new java.util.Random();
        boolean validPosition = false;
        
        while (!validPosition) {
            // Generate random position within game boundaries
            int x = random.nextInt(gameWidth);
            int y = random.nextInt(gameHeight);
            
            // Check if the generated position overlaps with snake body
            validPosition = true;
            for (Position segment : snakeBody) {
                if (segment.x == x && segment.y == y) {
                    validPosition = false;
                    break;
                }
            }
            
            // If position is valid, set it as food position
            if (validPosition) {
                this.position = new Position(x, y);
            }
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food
     */
    public Position getPosition() {
        return this.position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * This method doesn't need to do anything special currently,
     * but can be extended for future features.
     */
    public void consume() {
        // Food is consumed when snake moves to its position
        // This method can be extended for future features
    }
}