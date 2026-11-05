#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Game rules and state transition logic
 * 
 * The Rules class encapsulates all the game logic for determining
 * collisions, food consumption, and game state transitions. It provides
 * methods to evaluate the current game state and determine if the game
 * should continue or end.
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
     * @brief Check if the snake has collided with the map boundaries
     * 
     * This method evaluates whether the snake's head position is outside
     * the valid map boundaries. A collision occurs when the snake moves
     * beyond the map limits.
     * 
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return true if collision detected, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed food
     * 
     * This method determines if the snake's head position matches the
     * current food position. If so, the food is consumed and the snake
     * grows.
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return true if food was consumed, false otherwise
     */
    bool check_food_consumption(Snake& snake, Food& food) const;

    /**
     * @brief Update the game state based on current conditions
     * 
     * This method performs all necessary state updates including:
     * - Checking for collisions
     * - Checking for food consumption
     * - Updating snake length and score
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param map Reference to the game map
     * @return true if game should continue, false if game over
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    // Game rules parameters
    static constexpr int INITIAL_SNAKE_LENGTH = 1;
    static constexpr int FOOD_SCORE_VALUE = 10;
};

#endif // RULES_H