#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Defines the game rules and state transition logic.
 * 
 * The Rules class encapsulates all the game logic related to
 * collision detection, food consumption, and game state updates.
 * It provides methods to enforce game rules and determine game outcomes.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Check if the snake has collided with itself or the map boundaries.
     * 
     * @param snake Reference to the snake entity
     * @param map Reference to the game map
     * @return true if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food.
     * 
     * @param snake Reference to the snake entity
     * @param food Reference to the food entity
     * @return true if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     * 
     * This method handles the logic for updating the game after each move,
     * including growing the snake when food is consumed and checking for game over conditions.
     * 
     * @param snake Reference to the snake entity
     * @param food Reference to the food entity
     * @param map Reference to the game map
     * @return true if game should continue, false if game is over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    bool game_over_;    ///< Flag indicating if the game is over
};

#endif // RULES_H