/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** The game map used for generating food positions */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
        this.map = null;
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The position is chosen randomly, ensuring it doesn't overlap with the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that's not occupied by the snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within the map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            newPosition = new java.awt.Point(x, y);
            validPosition = true;
            
            // Check if the new position overlaps with any snake segment
            for (java.awt.Point segment : map.getSnakeSegments()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
        
        // Set the new food position
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This effectively removes the food from the game.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point, or null if food is consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}