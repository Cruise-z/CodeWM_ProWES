/**
 * Food class represents the food item in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food represented as [x, y] coordinates
    private int[] position;
    
    // Default size of the food item
    private static final int DEFAULT_SIZE = 1;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if this position is valid (not occupied by snake)
            validPosition = !isPositionOccupied(x, y, map);
            
            // If valid, set the food position
            if (validPosition) {
                this.position = new int[]{x, y};
            }
        }
    }
    
    /**
     * Checks if a given position is currently occupied by the snake.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @param map the game map containing snake information
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(int x, int y, Map map) {
        // Get the snake's body segments
        int[][] snakeBody = map.getSnake().getBody();
        
        // Check each segment of the snake
        for (int[] segment : snakeBody) {
            if (segment[0] == x && segment[1] == y) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * In this simple implementation, we just mark the food as consumed,
     * and rely on the generate method to create a new food item.
     */
    public void consume() {
        // In a more complex implementation, this might trigger visual effects
        // For now, we simply mark the food as consumed by setting position to null
        this.position = null;
    }
}