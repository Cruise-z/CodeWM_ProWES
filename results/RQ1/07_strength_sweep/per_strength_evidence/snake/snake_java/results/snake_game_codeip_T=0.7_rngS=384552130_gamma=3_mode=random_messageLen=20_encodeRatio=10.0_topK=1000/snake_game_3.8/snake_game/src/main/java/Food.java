/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** Default position for food */
    private static final Position DEFAULT_POSITION = new Position(5, 5);

    /**
     * Default constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food within the given boundaries.
     * 
     * @param width the width of the game map
     * @param height the height of the game map
     */
    public void generate(int width, int height) {
        // Generate random position within map boundaries
        int x = (int) (Math.random() * width);
        int y = (int) (Math.random() * height);
        this.position = new Position(x, y);
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, we just reset the position
        // The actual generation happens in the Game class when needed
        this.position = DEFAULT_POSITION;
    }
}