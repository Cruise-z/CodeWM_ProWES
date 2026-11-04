/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The game map that defines boundaries for food placement */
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
     * Generates a new food position on the game map.
     * The new position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with any snake segments.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake
        java.util.Random random = new java.util.Random();
        boolean validPosition = false;
        
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if the position is valid (not occupied by snake)
            validPosition = isPositionValid(x, y);
        }
    }
    
    /**
     * Checks if a given position is valid for placing food.
     * A position is valid if it's not occupied by any snake segment.
     *
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the position is valid, false otherwise
     */
    private boolean isPositionValid(int x, int y) {
        // Check if the position collides with any snake segment
        for (java.awt.Point segment : Snake.getSegments()) {
            if (segment.x == x && segment.y == y) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This indicates that the food has been eaten and needs to be regenerated.
     */
    public void consume() {
        this.position = null;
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