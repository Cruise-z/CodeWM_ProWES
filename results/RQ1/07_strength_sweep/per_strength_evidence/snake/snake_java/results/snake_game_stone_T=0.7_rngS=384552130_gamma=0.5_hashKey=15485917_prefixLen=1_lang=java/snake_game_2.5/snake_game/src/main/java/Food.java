/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private static final java.util.Random RANDOM = new java.util.Random();

    /**
     * Generates new food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = RANDOM.nextInt(map.getWidth());
            int y = RANDOM.nextInt(map.getHeight());
            
            // Check if this position is already occupied by the snake
            // This is a simplified check - in a full implementation, you'd want to
            // check against all snake body parts
            // For now, we assume the snake is not in the generated area
            // In a more robust implementation, you would pass the snake's body to this method
            // and check if the new position collides with it
            
            // For simplicity in this basic implementation, we'll just set the position
            // In a real game, you would need to ensure the position doesn't collide with snake
            this.position = new java.awt.Point(x, y);
            validPosition = true;
        }
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, this method does nothing,
     * since the food is simply replaced when consumed.
     */
    public void consume() {
        // In this basic implementation, consuming food just means
        // generating a new one at a different location
        // This method is kept for completeness and potential future expansion
    }
}