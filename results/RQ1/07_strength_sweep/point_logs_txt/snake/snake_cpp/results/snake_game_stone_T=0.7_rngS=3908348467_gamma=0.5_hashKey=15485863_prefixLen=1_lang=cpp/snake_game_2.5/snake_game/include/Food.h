#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * Handles food generation and consumption logic.
 */
class Food {
public:
    /**
     * @brief Default constructor for Food.
     */
    Food();

    /**
     * @brief Generate food at a random position on the game map.
     * 
     * The food position is set to a location that does not overlap with the snake.
     */
    void generate();

    /**
     * @brief Consume the food at the current position.
     * 
     * This method marks the food as consumed and prepares for generating new food.
     */
    void consume();

    /**
     * @brief Get the current position of the food.
     * 
     * @return Pair representing (x, y) coordinates of the food.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Check if food is currently present on the map.
     * 
     * @return True if food exists, false otherwise.
     */
    bool isPresent() const;

private:
    /**
     * @brief Current position of the food.
     */
    std::pair<int, int> position_;

    /**
     * @brief Flag indicating whether food is currently present.
     */
    bool present_;
};

#endif // FOOD_H