/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The game map where food is generated */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
    }
    
    /**
     * Generates food at a random position on the game map.
     * The position is chosen such that it does not overlap with the snake.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with the snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within the map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            newPosition = new java.awt.Point(x, y);
            validPosition = true;
            
            // Check if the new position collides with any snake segment
            for (java.awt.Point segment : map.getSnake().getSegments()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
        
        // Set the final valid position
        this.position = newPosition;
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * This method is a placeholder as the actual consumption is handled in the Game class.
     */
    public void consume() {
        // In a more complex implementation, this might trigger animations or sound effects
        // For now, we just mark the food as consumed by setting its position to null
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}