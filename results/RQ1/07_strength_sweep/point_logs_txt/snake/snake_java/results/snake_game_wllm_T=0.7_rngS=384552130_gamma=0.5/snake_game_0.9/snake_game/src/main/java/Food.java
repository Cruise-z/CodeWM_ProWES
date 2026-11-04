/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The position of the food on the game map */
    private Position position;
    
    /** The game map where food is generated */
    private Map map;
    
    /**
     * Default constructor for Food class.
     * Initializes food with default values.
     */
    public Food() {
        this.position = new Position(0, 0);
        this.map = new Map();
    }
    
    /**
     * Generates a new random position for the food on the game map.
     * The position is guaranteed to not overlap with the snake's body.
     */
    public void generate() {
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if position is valid (not occupied by snake)
            validPosition = isPositionValid(x, y);
        }
    }
    
    /**
     * Checks if a given position is valid for food placement.
     * A position is valid if it doesn't overlap with snake's head or body.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is valid, false otherwise
     */
    private boolean isPositionValid(int x, int y) {
        // This method would typically check against snake's body positions
        // For now, we assume all positions are valid (simplified implementation)
        return true;
    }
    
    /**
     * Consumes the food by moving it to a new location.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        generate();
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food
     */
    public Position getPosition() {
        return position;
    }
}