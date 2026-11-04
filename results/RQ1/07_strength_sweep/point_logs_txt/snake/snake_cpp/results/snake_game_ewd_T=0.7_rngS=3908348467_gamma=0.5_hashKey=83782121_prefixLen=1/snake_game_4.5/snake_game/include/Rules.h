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
 * collision detection, and food consumption events. It acts as the decision maker
 * for the game's progression and determines when the game should end.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the boundaries or itself.
     * 
     * @param snake Reference to the snake entity to check for collisions.
     * @param map Reference to the game map to check boundary collisions.
     * @return True if a collision has occurred; false otherwise.
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake Reference to the snake entity to check against food position.
     * @param food Reference to the food entity to check against snake head.
     * @return True if the snake head is at the same position as the food; false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles the logic for advancing the game state,
     * such as growing the snake when food is consumed or ending the game
     * when a collision occurs.
     * 
     * @param snake Reference to the snake entity whose state may change.
     * @param food Reference to the food entity whose state may change.
     * @param map Reference to the game map for boundary checks.
     * @return True if the game should continue; false if the game is over.
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    bool game_over_;  ///< Flag indicating whether the game has ended
};

#endif // RULES_H