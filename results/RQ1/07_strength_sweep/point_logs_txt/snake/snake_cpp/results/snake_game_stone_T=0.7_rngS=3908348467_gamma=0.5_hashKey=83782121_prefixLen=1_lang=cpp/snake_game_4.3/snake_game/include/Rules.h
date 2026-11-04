#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions
 * 
 * This class contains all the business logic for the snake game,
 * including collision detection, food consumption checking, and
 * game state updates.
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
     * @param snake Reference to the snake entity
     * @param map Reference to the game map
     * @return true if collision occurred
     * @return false if no collision
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed food
     * 
     * @param snake Reference to the snake entity
     * @param food Reference to the food entity
     * @return true if snake head is at same position as food
     * @return false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * This method handles state transitions such as growing the snake
     * when food is consumed and updating game over conditions.
     * 
     * @param snake Reference to the snake entity
     * @param food Reference to the food entity
     * @param map Reference to the game map
     * @return true if game should continue
     * @return false if game is over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members needed for current implementation
};

#endif // RULES_H