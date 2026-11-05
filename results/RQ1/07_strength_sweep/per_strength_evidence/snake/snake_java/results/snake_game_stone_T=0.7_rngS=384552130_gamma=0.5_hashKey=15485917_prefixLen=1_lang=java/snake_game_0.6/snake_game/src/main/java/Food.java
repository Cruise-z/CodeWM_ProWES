/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;

    /**
     * Constructor for the Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }

    /**
     * Generates food at a random position on the map.
     * Ensures the food does not appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Get map dimensions
        int width = map.getWidth();
        int height = map.getHeight();
        
        // Keep generating until we find a valid position
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            
            // Check if position is not occupied by snake
            validPosition = !map.isOccupiedBySnake(x, y);
            
            // If valid, set the position
            if (validPosition) {
                position.setLocation(x, y);
            }
        }
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }

    /**
     * Consumes the food (currently a placeholder method).
     * In a more complex implementation, this might trigger events or animations.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could be used for animations or sound effects
    }
}