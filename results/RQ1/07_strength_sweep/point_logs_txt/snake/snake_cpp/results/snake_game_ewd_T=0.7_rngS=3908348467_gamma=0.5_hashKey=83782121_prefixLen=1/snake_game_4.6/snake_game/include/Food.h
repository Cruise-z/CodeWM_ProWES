#ifndef FOOD_H
#define FOOD_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the generation, consumption, and positioning of food items
 * that the snake can eat to grow in length.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a random position on the map.
     */
    Food();

    /**
     * @brief Generates new food at a random position on the map.
     * 
     * Places the food at a location that does not overlap with the snake's body.
     */
    void generate();

    /**
     * @brief Consumes the food, removing it from the game.
     * 
     * Called when the snake collides with the food item. The food is removed
     * and a new one is generated.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A vector containing the x and y coordinates of the food.
     */
    std::vector<int> get_position() const;

    /**
     * @brief Checks if the food is currently on the map.
     * 
     * @return True if the food exists on the map; false otherwise.
     */
    bool is_active() const;

private:
    std::vector<int> position_;  ///< Current position of the food item
    bool active_;                ///< Flag indicating whether food is currently active/on the map
    static const int MAX_X = 20; ///< Maximum X coordinate for food placement
    static const int MAX_Y = 20; ///< Maximum Y coordinate for food placement
};

#endif // FOOD_H