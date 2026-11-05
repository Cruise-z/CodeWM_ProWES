#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * Handles collision detection, food consumption logic, and overall game state management.
 */
class Rules {
public:
    /**
     * @brief Default constructor for Rules.
     */
    Rules();

    /**
     * @brief Check if the snake collides with the boundaries of the map.
     * 
     * @param snake Reference to the snake object.
     * @param map Reference to the game map.
     * @return True if snake collides with map boundaries, false otherwise.
     */
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake collides with itself.
     * 
     * @param snake Reference to the snake object.
     * @return True if snake collides with itself, false otherwise.
     */
    bool checkSelfCollision(const Snake& snake) const;

    /**
     * @brief Check if the snake has consumed food.
     * 
     * @param snake Reference to the snake object.
     * @param food Reference to the food object.
     * @return True if snake head position matches food position, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     * 
     * This method handles game logic such as snake growth when food is consumed
     * and game over conditions when collisions occur.
     * 
     * @param snake Reference to the snake object.
     * @param food Reference to the food object.
     * @param map Reference to the game map.
     * @param game_over Reference to a boolean flag indicating if game is over.
     * @return True if game state was updated successfully, false otherwise.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

private:
    /**
     * @brief Flag indicating if game over condition has been met.
     */
    bool game_over_;
};

#endif // RULES_H