/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new int[2];
    }
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate random coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a non-overlapping position
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates
            position[0] = (int) (Math.random() * maxX);
            position[1] = (int) (Math.random() * maxY);
            
            // Check if position overlaps with snake body
            validPosition = !isOverlappingWithSnake(map.getSnake());
        }
    }
    
    /**
     * Checks if the food position overlaps with any segment of the snake.
     *
     * @param snake The snake to check against
     * @return true if overlapping, false otherwise
     */
    private boolean isOverlappingWithSnake(Snake snake) {
        int[][] snakeBody = snake.getBody();
        for (int[] segment : snakeBody) {
            if (segment[0] == position[0] && segment[1] == position[1]) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * In this implementation, we simply mark the food as consumed
     * by setting its position to an invalid coordinate.
     */
    public void consume() {
        // Mark food as consumed by setting to invalid position
        position[0] = -1;
        position[1] = -1;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}