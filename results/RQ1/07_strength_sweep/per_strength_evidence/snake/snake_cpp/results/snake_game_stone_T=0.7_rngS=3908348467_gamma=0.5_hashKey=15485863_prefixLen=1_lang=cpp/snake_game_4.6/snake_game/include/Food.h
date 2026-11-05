#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * Handles food generation, consumption, and position tracking.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food object with default position.
     */
    Food();

    /**
     * @brief Gets the current position of the food.
     * @return Position as a pair of integers (x, y).
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Sets the position of the food.
     * @param position New position as a pair of integers (x, y).
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Generates new food at a random position.
     * @param max_x Maximum x coordinate for generation.
     * @param max_y Maximum y coordinate for generation.
     */
    void generate(int max_x, int max_y);

    /**
     * @brief Consumes the food, typically called when snake eats it.
     */
    void consume();

private:
    std::pair<int, int> position_;  ///< Current position of the food
    bool consumed_;                 ///< Flag indicating if food has been consumed
};

#endif // FOOD_H