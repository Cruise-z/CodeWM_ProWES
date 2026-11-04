#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Game rules and state transition engine
 * 
 * This class encapsulates all the game rules including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check if the snake has collided with itself or the map boundaries
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return true if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return true if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions
     * 
     * This method handles the logic for updating the game state,
     * such as growing the snake when food is consumed.
     * 
     * @param snake The snake whose state may change
     * @param food The food whose state may change
     */
    void updateGameState(Snake& snake, Food& food) const;

private:
    // No private members needed for current implementation
};

#endif // RULES_H