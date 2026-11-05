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
     * Default constructor for Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
        this.map = null;
    }
    
    /**
     * Generates food at a random position on the map.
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
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}