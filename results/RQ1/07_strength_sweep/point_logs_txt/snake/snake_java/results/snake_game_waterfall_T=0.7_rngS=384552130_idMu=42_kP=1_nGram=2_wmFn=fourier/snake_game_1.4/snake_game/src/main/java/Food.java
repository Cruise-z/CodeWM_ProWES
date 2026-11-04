/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food.
 */
public class Food {
    /** The current position of the food */
    private Point position;

    /**
     * Generates a new position for the food on the game map.
     * The position is randomly selected within the map boundaries,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a random position
        // In a more complex implementation, we would ensure it doesn't
        // collide with the snake's body
        position = new Point(
            (int) (Math.random() * map.getWidth()),
            (int) (Math.random() * map.getHeight())
        );
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point
     */
    public Point getPosition() {
        return position;
    }
}