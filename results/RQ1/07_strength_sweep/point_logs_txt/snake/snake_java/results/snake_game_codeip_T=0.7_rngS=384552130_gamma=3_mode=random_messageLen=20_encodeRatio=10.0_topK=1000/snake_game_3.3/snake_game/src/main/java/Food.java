/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food item
    private Position position;
    
    /**
     * Generates food at a random position on the game map.
     * The position is chosen such that it doesn't overlap with the snake's body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a valid position
        while (true) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if this position is not occupied by the snake
            if (!isPositionOccupied(x, y, map)) {
                this.position = new Position(x, y);
                break;
            }
        }
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @param map The game map containing snake information
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(int x, int y, Map map) {
        // Check if any part of the snake occupies this position
        for (Position segment : map.getSnakeBody()) {
            if (segment.x == x && segment.y == y) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position of the food
     */
    public Position getPosition() {
        return this.position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, we just mark the food as consumed
     * by setting its position to null.
     * In a more complex implementation, this might trigger additional logic.
     */
    public void consume() {
        this.position = null;
    }
}