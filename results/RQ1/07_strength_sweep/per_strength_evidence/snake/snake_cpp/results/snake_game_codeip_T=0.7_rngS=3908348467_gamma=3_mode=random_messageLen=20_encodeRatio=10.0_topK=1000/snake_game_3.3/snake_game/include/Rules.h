#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions
 * 
 * The Rules class contains all the business logic for determining
 * game state changes, collision detection, and food consumption.
 * It encapsulates the core game mechanics that define how the game behaves.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Destroy the Rules object
     */
    ~Rules();

    /**
     * @brief Check if the snake has collided with boundaries or itself
     * 
     * Determines whether the snake's head position is outside the map boundaries
     * or collides with any of its own body segments.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return true If a collision occurred
     * @return false If no collision occurred
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed food
     * 
     * Determines whether the snake's head is currently positioned at the same
     * location as the food item.
     * 
     * @param snake The snake to check for food consumption
     * @param food The food item to check against
     * @return true If the snake has consumed the food
     * @return false If the snake has not consumed the food
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * Applies all necessary state transitions for the current game tick,
     * including updating snake length when food is consumed and checking
     * for game over conditions.
     * 
     * @param snake The snake whose state may change
     * @param food The food whose state may change
     * @param map The game map (used for collision checks)
     * @return true If the game should continue
     * @return false If the game has ended
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    // No private members needed for this implementation
};

#endif // RULES_H