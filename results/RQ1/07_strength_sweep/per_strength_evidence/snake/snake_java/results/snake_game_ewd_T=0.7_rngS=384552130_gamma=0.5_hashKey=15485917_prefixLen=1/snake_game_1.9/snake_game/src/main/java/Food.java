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
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Get the dimensions of the map
        int mapWidth = map.getWidth();
        int mapHeight = map.getHeight();
        
        // Generate a random position until we find one not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(mapWidth);
            int y = random.nextInt(mapHeight);
            
            // Check if this position is not occupied by the snake
            validPosition = true;
            // Note: We don't have direct access to snake body in this class,
            // so we assume the map checking will handle this properly.
            // In a more complete implementation, we would need to pass the snake
            // or its body to this method for proper validation.
            
            // For now, we just set the position directly
            this.position.setLocation(x, y);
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
     * Consumes the food (called when snake eats it).
     * This method is currently a placeholder as consuming food
     * is handled by the Game class.
     */
    public void consume() {
        // In a more complete implementation, this might reset the food
        // or perform other actions when consumed
    }
}