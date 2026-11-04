#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods for 
 * generating new food and consuming existing food.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates new food at the specified position.
     * 
     * @param position The coordinates where the food should be generated.
     */
    void generate(std::pair<int, int> position);

    /**
     * @brief Consumes the current food.
     * 
     * Marks the food as consumed, typically used when the snake eats it.
     */
    void consume();

    /**
     * @brief Checks if food is currently available.
     * 
     * @return True if food exists, false otherwise.
     */
    bool isAvailable() const;

    /**
     * @brief Gets the food's position.
     * 
     * @return The coordinates of the food's position.
     */
    std::pair<int, int> getPosition() const;

private:
    std::pair<int, int> position_;  ///< Position of the food on the game map
    bool available_;                ///< Flag indicating if food is currently available
};

#endif // FOOD_H