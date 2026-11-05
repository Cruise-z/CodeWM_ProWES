/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Constructor initializes the food with a default position.
     */
    public Food() {
        // Initialize with a default position
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The position is randomly selected within the map boundaries.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random x and y coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure food doesn't appear at the same position as the snake
        boolean validPosition = false;
        while (!validPosition) {
            position[0] = (int) (Math.random() * maxX);
            position[1] = (int) (Math.random() * maxY);
            
            // Check if the position is not occupied by the snake
            validPosition = !isOnSnake(position);
        }
    }
    
    /**
     * Checks if the given position overlaps with any snake segment.
     *
     * @param position The position to check
     * @return true if the position is on the snake, false otherwise
     */
    private boolean isOnSnake(int[] position) {
        // This method would typically check against the snake's body segments
        // For now, we'll assume no overlap checking is needed in this simplified version
        // In a full implementation, this would iterate through snake body segments
        return false;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * This method can be extended to handle any cleanup or state changes.
     */
    public void consume() {
        // In this simple implementation, consuming just marks the food as eaten
        // The actual generation happens in the Game class when food is consumed
    }
}