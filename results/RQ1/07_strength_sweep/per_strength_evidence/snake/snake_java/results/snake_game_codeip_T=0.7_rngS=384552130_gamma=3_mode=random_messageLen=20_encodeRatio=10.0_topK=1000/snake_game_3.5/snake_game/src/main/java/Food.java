/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food on the game grid
    private Position position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if this position is already occupied by snake
            Position newPosition = new Position(x, y);
            validPosition = !map.isOccupiedBySnake(newPosition);
            
            // Also ensure it doesn't collide with existing food (shouldn't happen in practice)
            if (position != null) {
                validPosition = validPosition && !position.equals(newPosition);
            }
        }
        
        // Set the new position
        position = new Position(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, we just mark the food as consumed
     * by setting its position to null.
     * Note: In a more complex implementation, this might trigger regeneration.
     */
    public void consume() {
        position = null;
    }
}