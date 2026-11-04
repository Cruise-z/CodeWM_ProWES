/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private Position position;

    /**
     * Constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if position is not occupied by snake
            validPosition = true;
            
            // Check head position
            if (x == map.getSnakeHead().x && y == map.getSnakeHead().y) {
                validPosition = false;
            }
            
            // Check body positions
            if (validPosition) {
                for (Position segment : map.getSnakeBody()) {
                    if (x == segment.x && y == segment.y) {
                        validPosition = false;
                        break;
                    }
                }
            }
            
            // If position is valid, set it
            if (validPosition) {
                position.x = x;
                position.y = y;
            }
        }
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
}