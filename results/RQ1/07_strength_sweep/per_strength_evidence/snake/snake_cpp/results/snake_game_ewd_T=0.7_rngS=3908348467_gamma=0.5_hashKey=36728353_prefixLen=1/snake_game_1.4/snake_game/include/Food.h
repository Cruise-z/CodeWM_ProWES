#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents food in the game
 * 
 * This class manages the food's position and provides functionality
 * for generating and consuming food items.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food with a default invalid position.
     */
    Food();

    /**
     * @brief Generate food at a random position within the map boundaries
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    void generate(int width, int height);

    /**
     * @brief Consume the food (typically called when snake eats it)
     * 
     * Marks the food as consumed and prepares it for regeneration.
     */
    void consume();

    /**
     * @brief Get the current position of the food
     * 
     * @return std::pair<int, int> The x,y coordinates of the food
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Check if food is currently available (not consumed)
     * 
     * @return true if food is available, false otherwise
     */
    bool isAvailable() const;

private:
    std::pair<int, int> position_; ///< The food's current position
    bool available_;               ///< Whether the food is currently available
};

#endif // FOOD_H