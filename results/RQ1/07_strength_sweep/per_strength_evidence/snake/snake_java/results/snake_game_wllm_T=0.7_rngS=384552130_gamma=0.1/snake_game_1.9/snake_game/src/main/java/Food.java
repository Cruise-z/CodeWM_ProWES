/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions on the game map
 * and provides methods to access the food's current position.
 */
public class Food {
    /** The current position of the food item */
    private java.awt.Point position;
    
    /** Random number generator for placing food at random locations */
    private static final java.util.Random RANDOM = new java.util.Random();

    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }

    /**
     * Generates a new random position for the food on the given game map.
     * The position is guaranteed to not overlap with the snake's current segments.
     *
     * @param map The game map where food needs to be placed
     */
    public void generate(Map map) {
        // Get the snake segments to avoid placing food on top of the snake
        java.util.List<java.awt.Point> snakeSegments = map.getSnake().getSegments();
        
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within the map boundaries
            int x = RANDOM.nextInt(map.getWidth());
            int y = RANDOM.nextInt(map.getHeight());
            
            // Create a temporary point for the new food position
            java.awt.Point newPosition = new java.awt.Point(x, y);
            
            // Check if this position overlaps with any snake segment
            boolean overlaps = false;
            for (java.awt.Point segment : snakeSegments) {
                if (segment.equals(newPosition)) {
                    overlaps = true;
                    break;
                }
            }
            
            // If no overlap, this is a valid position
            if (!overlaps) {
                this.position = newPosition;
                validPosition = true;
            }
        }
    }

    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}