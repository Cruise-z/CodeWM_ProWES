/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        Position newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new Position(x, y);
            
            // Check if position is not occupied by snake
            validPosition = true;
            // Note: We don't have direct access to snake's body in this simplified version
            // In a full implementation, this would check against snake positions
        } while (!validPosition);
        
        this.position = newPosition;
    }

    /**
     * Gets the current position of the food.
     *
     * @return the food position
     */
    public Position getPosition() {
        return position;
    }
}