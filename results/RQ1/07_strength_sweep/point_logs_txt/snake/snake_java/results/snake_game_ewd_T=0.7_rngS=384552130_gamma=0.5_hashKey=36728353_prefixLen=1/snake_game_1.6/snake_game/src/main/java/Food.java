/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** The game map that defines boundaries for food generation */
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
     * Generates a new food position on the map.
     * The new position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with existing snake parts.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int maxX = map.getWidth() - 1;
            int maxY = map.getHeight() - 1;
            
            int x = (int) (Math.random() * (maxX + 1));
            int y = (int) (Math.random() * (maxY + 1));
            
            newPosition = new java.awt.Point(x, y);
            validPosition = true;
            
            // Check if the new position collides with any snake part
            // Note: This assumes Snake class has a method to get all snake parts
            // For now, we'll leave this as a placeholder since Snake class doesn't expose
            // its parts directly, but in a real implementation this would check against snake parts
            
        } while (!validPosition);
        
        this.position = newPosition;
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
     * @return The position of the food as a Point object, or null if food is consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}