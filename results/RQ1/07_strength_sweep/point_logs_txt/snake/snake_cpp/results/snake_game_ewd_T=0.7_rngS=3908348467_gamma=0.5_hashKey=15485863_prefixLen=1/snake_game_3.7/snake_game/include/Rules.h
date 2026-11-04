#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Manages game rules and state transitions
 * 
 * This class implements the core game logic including collision detection,
 * food consumption checks, and game state updates.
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
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return true if collision occurred
     * @return false if no collision
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return true if food was consumed
     * @return false if food was not consumed
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param map Reference to the game map
     * @return true if game should continue
     * @return false if game should end
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Private helper methods for internal use
    bool isSelfCollision(const Snake& snake) const;
    bool isBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H