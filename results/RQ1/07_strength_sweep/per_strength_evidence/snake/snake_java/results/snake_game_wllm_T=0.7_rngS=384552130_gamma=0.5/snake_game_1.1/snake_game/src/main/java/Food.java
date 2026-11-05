/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;

    /**
     * Default constructor for Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        if (map == null) {
            throw new IllegalArgumentException("Map cannot be null");
        }
        
        // Keep generating until we find a valid position
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position overlaps with snake body
            validPosition = !map.isOccupied(x, y);
            
            // If position is valid, set it as food position
            if (validPosition) {
                position.setLocation(x, y);
            }
        }
    }

    /**
     * Consumes the food by moving it to a new location.
     * This method is called when the snake eats the food.
     *
     * @param map The game map where food should be moved
     */
    public void consume(Map map) {
        generate(map);
    }

    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}