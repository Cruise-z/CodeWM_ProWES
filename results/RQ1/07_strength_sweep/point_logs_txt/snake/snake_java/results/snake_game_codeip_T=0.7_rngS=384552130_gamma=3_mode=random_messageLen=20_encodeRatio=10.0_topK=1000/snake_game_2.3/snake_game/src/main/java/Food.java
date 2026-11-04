/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private static final java.util.Random RANDOM = new java.util.Random();
    
    /**
     * Default constructor for Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        boolean validPosition = false;
        while (!validPosition) {
            int x = RANDOM.nextInt(maxX + 1);
            int y = RANDOM.nextInt(maxY + 1);
            position.setLocation(x, y);
            
            // Check if position is not occupied by snake
            validPosition = !map.isOccupied(position);
        }
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In a simple implementation, we just mark the food as consumed
        // In a more complex scenario, this might reset the food position
        position.setLocation(-1, -1); // Mark as invalid position
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
}