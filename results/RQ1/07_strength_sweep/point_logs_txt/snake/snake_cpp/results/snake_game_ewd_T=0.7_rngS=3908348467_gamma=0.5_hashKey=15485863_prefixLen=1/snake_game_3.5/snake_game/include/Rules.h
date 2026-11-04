#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Game rules and state transition manager
 * 
 * This class encapsulates all the game rules including collision detection,
 * food consumption checks, and game state updates. It serves as the rule engine
 * for the snake game.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check for collisions between snake and boundaries/walls
     * 
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return true if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if snake has consumed food
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return true if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * This method handles the state transitions in the game such as
     * growing the snake when food is consumed or ending the game when
     * collision occurs.
     * 
     * @param snake Reference to the snake object to potentially grow
     * @param food Reference to the food object to potentially consume
     * @param map Reference to the game map
     * @return true if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members required for this implementation
};

#endif // RULES_H