/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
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
     * Generates food at a random position on the map.
     * The position is chosen such that it does not overlap with the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with the snake
        java.awt.Point newPosition;
        boolean validPosition = false;
        
        do {
            // Generate random coordinates within the map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is not occupied by the snake
            validPosition = !map.isOccupied(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This indicates that the food has been eaten.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point, or null if consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}