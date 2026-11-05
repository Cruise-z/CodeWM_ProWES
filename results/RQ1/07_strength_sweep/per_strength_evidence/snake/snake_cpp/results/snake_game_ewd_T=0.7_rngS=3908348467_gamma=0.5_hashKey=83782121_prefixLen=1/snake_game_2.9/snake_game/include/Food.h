#ifndef FOOD_H
#define FOOD_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the generation, positioning, and consumption of food items.
 * It provides methods to manage food placement and interaction with the snake.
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
     * 
     * @param map Reference to the game map to determine valid positions.
     * @param snake Reference to the snake to avoid placing food on top of it.
     */
    void generate(const Map& map, const Snake& snake);

    /**
     * @brief Consumes the food, removing it from the game.
     * 
     * Called when the snake eats the food. The food is removed from its current position.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A vector containing the x and y coordinates of the food.
     */
    std::vector<int> get_position() const;

    /**
     * @brief Checks if food is currently active (exists on the map).
     * 
     * @return True if the food exists, false otherwise.
     */
    bool is_active() const;

private:
    std::vector<int> position_;  ///< Position of the food on the map
    bool active_;                ///< Flag indicating whether food is currently on the map
};

#endif // FOOD_H