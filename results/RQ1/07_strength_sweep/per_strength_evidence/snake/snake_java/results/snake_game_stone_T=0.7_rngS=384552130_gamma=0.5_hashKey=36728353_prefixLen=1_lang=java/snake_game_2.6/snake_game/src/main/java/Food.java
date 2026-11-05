/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }
    
    /**
     * Generates food at a random position on the game map.
     * The position is chosen to avoid overlapping with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is valid (not occupied by snake)
            validPosition = !map.isOccupied(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by setting its position to an invalid location.
     * This effectively removes the food from the game until the next generation.
     */
    public void consume() {
        // Set position to an invalid location (outside the map)
        this.position.setLocation(-1, -1);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
}