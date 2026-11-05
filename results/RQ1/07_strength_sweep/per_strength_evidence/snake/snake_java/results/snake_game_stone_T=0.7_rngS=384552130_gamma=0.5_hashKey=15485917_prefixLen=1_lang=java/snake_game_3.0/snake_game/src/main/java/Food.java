/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private Position position;

    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        Position newPosition;
        boolean validPosition;
        
        do {
            newPosition = new Position(
                (int) (Math.random() * maxX),
                (int) (Math.random() * maxY)
            );
            
            // Check if the new position is not on the snake
            validPosition = true;
            
            // Check head position
            if (newPosition.equals(map.getSnakeHead())) {
                validPosition = false;
            }
            
            // Check body positions
            if (validPosition) {
                for (Position segment : map.getSnakeBody()) {
                    if (newPosition.equals(segment)) {
                        validPosition = false;
                        break;
                    }
                }
            }
        } while (!validPosition);
        
        this.position = newPosition;
    }

    /**
     * Gets the current position of the food.
     *
     * @return the food position
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Consumes the food (currently a placeholder).
     * In a more complex implementation, this might handle effects or animations.
     */
    public void consume() {
        // Placeholder for food consumption logic
        // Could include sound effects, animations, etc.
    }
}