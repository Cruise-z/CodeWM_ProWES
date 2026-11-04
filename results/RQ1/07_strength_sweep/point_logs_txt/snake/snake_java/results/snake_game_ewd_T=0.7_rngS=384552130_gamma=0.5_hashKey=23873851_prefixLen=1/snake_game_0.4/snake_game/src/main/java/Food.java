/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food at random positions on the map and consumption
 * when the snake head occupies the same position.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Constructs a new Food instance with no initial position.
     */
    public Food() {
        this.position = null;
    }
    
    /**
     * Generates food at a random valid position on the given map.
     * The position is guaranteed to not overlap with any snake segments.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        if (map == null) {
            throw new IllegalArgumentException("Map cannot be null");
        }
        
        // Generate a random position until we find one not occupied by snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if position is valid (not occupied by snake)
            validPosition = !map.isOccupiedBySnake(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This indicates that the food has been eaten by the snake.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point, or null if consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}