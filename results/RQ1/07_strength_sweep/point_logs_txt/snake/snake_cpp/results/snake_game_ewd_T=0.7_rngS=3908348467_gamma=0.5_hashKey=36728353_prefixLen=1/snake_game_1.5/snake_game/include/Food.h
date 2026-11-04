#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It provides functionality to generate food at random positions on the map
 * and to determine when the snake has consumed the food.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generate food at a random position on the map.
     * 
     * Places the food at a random coordinate within the specified map boundaries.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    void generate(int width, int height);

    /**
     * @brief Check if the food has been consumed by the snake.
     * 
     * Determines whether the snake's head is at the same position as the food.
     * 
     * @param snakeHead The current position of the snake's head.
     * @return true if the snake head is at the food position, false otherwise.
     */
    bool consume(const std::pair<int, int>& snakeHead) const;

    /**
     * @brief Get the current position of the food.
     * 
     * @return std::pair<int, int> The x,y coordinates of the food.
     */
    std::pair<int, int> getPosition() const;

private:
    std::pair<int, int> position_;  ///< Current position of the food on the map
};

#endif // FOOD_H