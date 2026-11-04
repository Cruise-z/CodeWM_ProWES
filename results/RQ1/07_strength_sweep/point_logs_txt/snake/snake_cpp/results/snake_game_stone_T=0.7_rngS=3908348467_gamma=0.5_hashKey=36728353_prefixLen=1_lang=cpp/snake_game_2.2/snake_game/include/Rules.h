#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transition logic.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state
 * updates. It acts as the decision maker for the game's flow.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance with default settings.
     * 
     * Initializes the rules engine with default parameters.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries.
     * 
     * Determines whether the snake's head position is outside the valid
     * map boundaries.
     * 
     * @param snake The snake entity to check
     * @param map The game map containing boundary information
     * @return True if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * Determines whether the snake's head position matches the food's
     * position, indicating food consumption.
     * 
     * @param snake The snake entity to check
     * @param food The food item to check against
     * @return True if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies the necessary state changes such as growing the snake
     * when food is consumed. This method orchestrates the side effects
     * of game events.
     * 
     * @param snake The snake entity to update
     * @param food The food item to potentially consume
     * @param map The game map for boundary checks
     * @return True if the game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members required for this implementation
};

#endif // RULES_H