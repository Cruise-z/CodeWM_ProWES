#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Game rules and state transition manager
 * 
 * This class encapsulates all the game rules including collision detection,
 * food consumption checks, and game state updates. It provides the logic
 * for determining valid game states and transitions.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check if the snake has collided with itself or boundaries
     * 
     * This method determines if the snake's head position is either
     * outside the map boundaries or collides with any part of its own body.
     * 
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return True if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food
     * 
     * This method determines if the snake's head is at the same position
     * as the food, indicating consumption.
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return True if food is consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions
     * 
     * This method handles the state transitions in the game such as
     * growing the snake when food is consumed, or ending the game when
     * a collision occurs.
     * 
     * @param snake Reference to the snake object to potentially grow
     * @param food Reference to the food object to potentially consume
     * @param map Reference to the game map
     * @param game_over Reference to a boolean flag indicating game over state
     * @return True if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

private:
    // No private members required for this implementation
};

#endif // RULES_H