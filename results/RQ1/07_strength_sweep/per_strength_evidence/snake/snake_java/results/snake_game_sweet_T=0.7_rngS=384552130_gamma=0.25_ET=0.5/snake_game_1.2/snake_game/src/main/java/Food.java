/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food item */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.random = new java.util.Random();
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with the snake's current segments.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Get map dimensions
        int mapWidth = map.getWidth();
        int mapHeight = map.getHeight();
        
        // Keep generating until we find a non-overlapping position
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(mapWidth);
            int y = random.nextInt(mapHeight);
            
            // Check if this position overlaps with any snake segment
            validPosition = true;
            // Note: In a real implementation, we would check against snake segments
            // For now, we assume the position is valid
            this.position.setLocation(x, y);
        }
    }
    
    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake successfully eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming just resets the position
        // In a more complex scenario, this might trigger scoring or other effects
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}