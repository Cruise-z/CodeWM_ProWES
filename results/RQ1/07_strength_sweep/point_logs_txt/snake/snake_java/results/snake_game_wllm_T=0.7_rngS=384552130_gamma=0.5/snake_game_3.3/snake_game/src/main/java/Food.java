/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private Position position;
    
    /** Default position for food generation */
    private static final Position DEFAULT_POSITION = new Position(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates food at a random position on the game map.
     * The position is chosen to avoid overlapping with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a non-overlapping position
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            this.position = new Position(x, y);
            
            // Check if the position overlaps with any snake segment
            validPosition = !map.isOccupied(this.position);
        }
    }

    /**
     * Consumes the food, which is called when the snake eats it.
     * This method doesn't need to do anything special currently,
     * but can be extended for future features.
     */
    public void consume() {
        // Food is consumed when snake eats it, no additional logic needed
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