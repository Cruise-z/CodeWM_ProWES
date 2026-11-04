#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions.
 * 
 * This class contains the core game logic including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Default constructor for Rules.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * @param snake The snake to check for collisions.
     * @param map The game map to check against.
     * @return True if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake The snake to check.
     * @param food The food to check against.
     * @return True if the snake head is at the same position as the food, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles the logic for growing the snake when food is consumed
     * and generating new food at a different location.
     * 
     * @param snake The snake whose state needs to be updated.
     * @param food The food whose state needs to be updated.
     * @param map The game map used for boundary checks.
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /** @brief Flag indicating whether the game is currently running. */
    bool is_running_;
};

#endif // RULES_H