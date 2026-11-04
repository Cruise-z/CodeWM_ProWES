#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It provides methods to generate food at random positions and handle
 * the consumption of food by the snake.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with default settings, typically at a random position
     * within the game map.
     */
    Food();

    /**
     * @brief Generates food at a random valid position on the map.
     * 
     * Places the food item at a random position that is not occupied by the snake.
     * 
     * @param map The game map where food should be generated
     */
    void generate(const Map& map);

    /**
     * @brief Consumes the food, typically called when the snake eats it.
     * 
     * Marks the food as consumed and prepares it for regeneration.
     */
    void consume();

    /**
     * @brief Checks if food has been consumed.
     * 
     * @return true if the food has been consumed, false otherwise
     */
    bool isConsumed() const;

    /**
     * @brief Gets the current x-coordinate of the food.
     * 
     * @return The x-coordinate of the food position
     */
    int getX() const;

    /**
     * @brief Gets the current y-coordinate of the food.
     * 
     * @return The y-coordinate of the food position
     */
    int getY() const;

private:
    /** @brief The x-coordinate of the food position */
    int x_;

    /** @brief The y-coordinate of the food position */
    int y_;

    /** @brief Flag indicating whether the food has been consumed */
    bool consumed_;
};

#endif // FOOD_H