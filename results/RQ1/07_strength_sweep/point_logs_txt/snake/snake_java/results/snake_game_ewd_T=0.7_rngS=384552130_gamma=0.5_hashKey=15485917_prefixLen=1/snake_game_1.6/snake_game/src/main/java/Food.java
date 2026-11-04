/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;

    /**
     * Constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }

    /**
     * Generates food at a random position on the map.
     * Ensures the food does not appear on top of the snake.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        java.util.List<java.awt.Point> snakeBody = map.getSnakeBody();
        
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            java.awt.Point newPosition = new java.awt.Point(x, y);
            
            // Check if the new position overlaps with snake body
            validPosition = true;
            for (java.awt.Point segment : snakeBody) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
            
            // If position is valid, set it as food position
            if (validPosition) {
                position = newPosition;
            }
        }
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Consumes the food (called when snake eats it).
     * In this implementation, we just mark the food as consumed
     * by setting its position to an invalid location.
     * The actual generation happens in the generate method.
     */
    public void consume() {
        // Mark food as consumed by setting it to an invalid position
        position.setLocation(-1, -1);
    }
}