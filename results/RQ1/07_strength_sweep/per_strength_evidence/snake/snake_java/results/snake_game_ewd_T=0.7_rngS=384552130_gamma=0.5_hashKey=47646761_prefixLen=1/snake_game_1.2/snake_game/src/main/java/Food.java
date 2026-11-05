/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation at random positions and provides access to its current position.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;

    /**
     * Generates food at a random position on the map, ensuring it doesn't appear
     * on top of the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if this position is occupied by the snake
            validPosition = true;
            for (java.awt.Point segment : map.getSnakeBody()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
        
        // Set the new position
        this.position = newPosition;
    }

    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}