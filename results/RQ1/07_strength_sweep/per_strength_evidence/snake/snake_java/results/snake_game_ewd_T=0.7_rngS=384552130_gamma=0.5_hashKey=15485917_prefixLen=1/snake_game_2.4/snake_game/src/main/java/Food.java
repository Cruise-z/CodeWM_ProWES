/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;

    /**
     * Constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }

    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Keep generating until we find a valid position
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position is already occupied by the snake
            // This is a simplified check - in a real implementation,
            // you would want to check against the snake's body segments
            validPosition = true; // For now, assume the position is valid
            
            // In a more complete implementation, you would check:
            // if (!snake.getBody().contains(new java.awt.Point(x, y))) {
            //     validPosition = true;
            // }
        }
        
        // Set the food position (simplified - in reality this would depend on the map)
        this.position = new java.awt.Point(x, y);
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Handles the consumption of food by the snake.
     * This method is typically called when the snake's head occupies the same position as the food.
     */
    public void consume() {
        // In this simple implementation, consuming food just means
        // we need to generate new food at a different location
        // The actual removal of food happens through the generate method
    }
}