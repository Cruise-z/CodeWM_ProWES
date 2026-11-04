/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation at random positions and consumption when eaten by the snake.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        java.util.Random random = new java.util.Random();
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        boolean validPosition = false;
        while (!validPosition) {
            int x = random.nextInt(maxX + 1);
            int y = random.nextInt(maxY + 1);
            
            // Check if this position is already occupied by the snake
            if (!isPositionOccupied(x, y, map)) {
                position = new java.awt.Point(x, y);
                validPosition = true;
            }
        }
    }
    
    /**
     * Checks if a given position is currently occupied by the snake.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @param map The game map containing snake information
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(int x, int y, Map map) {
        // Get the snake's body segments
        java.util.List<java.awt.Point> snakeBody = map.getSnake().getBody();
        
        // Check each segment of the snake
        for (java.awt.Point segment : snakeBody) {
            if (segment.x == x && segment.y == y) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this simple implementation, we just mark the food as consumed
     * by setting its position to null.
     */
    public void consume() {
        position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point, or null if consumed
     */
    public java.awt.Point getPosition() {
        return position;
    }
}