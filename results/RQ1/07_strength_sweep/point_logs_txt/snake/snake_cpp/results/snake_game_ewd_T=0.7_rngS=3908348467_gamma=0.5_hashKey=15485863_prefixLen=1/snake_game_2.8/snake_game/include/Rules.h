#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Game rules and state transition manager
 * 
 * This class encapsulates all the game logic rules including
 * collision detection, food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check if the snake has collided with itself or boundaries
     * @param snake The snake object to check
     * @param map The game map to check against
     * @return True if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food
     * @param snake The snake object to check
     * @param food The food object to check
     * @return True if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions
     * @param snake Reference to the snake object to update
     * @param food Reference to the food object to update
     * @param map Reference to the game map
     * @return True if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /**
     * @brief Check if snake collides with its own body
     * @param snake The snake object to check
     * @return True if collision with body occurred, false otherwise
     */
    bool checkBodyCollision(const Snake& snake) const;

    /**
     * @brief Check if snake is out of map bounds
     * @param snake The snake object to check
     * @param map The game map to check against
     * @return True if snake is out of bounds, false otherwise
     */
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H