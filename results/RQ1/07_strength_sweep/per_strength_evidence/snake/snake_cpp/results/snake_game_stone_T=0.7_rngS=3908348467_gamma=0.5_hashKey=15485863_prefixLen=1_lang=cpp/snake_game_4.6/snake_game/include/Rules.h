#ifndef RULES_H
#define RULES_H

#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 * Handles collision detection, food consumption logic, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules object.
     */
    Rules();

    /**
     * @brief Checks if the snake collides with the map boundaries.
     * @param snake Reference to the Snake object.
     * @param map Reference to the Map object.
     * @return True if collision with boundaries occurs, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * @param snake Reference to the Snake object.
     * @param food Reference to the Food object.
     * @return True if snake head position matches food position, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * @param snake Reference to the Snake object.
     * @param food Reference to the Food object.
     * @param map Reference to the Map object.
     * @return True if game should continue, false if game over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members required for this implementation
};

#endif // RULES_H