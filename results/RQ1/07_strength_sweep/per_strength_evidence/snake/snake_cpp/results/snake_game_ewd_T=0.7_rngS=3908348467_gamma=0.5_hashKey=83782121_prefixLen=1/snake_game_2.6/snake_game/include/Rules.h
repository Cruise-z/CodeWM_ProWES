#ifndef RULES_H
#define RULES_H

#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state,
 * collision detection, food consumption, and game over conditions.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the boundaries.
     * 
     * @param snake Reference to the snake entity to check for collisions.
     * @param map Reference to the game map to check boundary collisions.
     * @return True if a collision occurred, false otherwise.
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @return True if the snake's head position matches the food position, false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles the logic for growing the snake when food is consumed
     * and checking for game over conditions.
     * 
     * @param snake Reference to the snake entity to potentially grow.
     * @param food Reference to the food entity to possibly consume.
     * @param map Reference to the game map for boundary checks.
     * @return True if the game should continue, false if game over.
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    static const int GAME_OVER_SCORE = -1;  ///< Score indicating game over state
};

#endif // RULES_H