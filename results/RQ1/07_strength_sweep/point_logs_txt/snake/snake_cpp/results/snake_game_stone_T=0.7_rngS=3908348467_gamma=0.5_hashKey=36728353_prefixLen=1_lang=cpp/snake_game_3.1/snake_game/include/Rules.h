#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Defines the game rules and state transitions.
 * 
 * The Rules class encapsulates all the game logic related to
 * collision detection, food consumption, and game state updates.
 * It provides methods to check game conditions and update the game state
 * based on the current positions of the snake, food, and map boundaries.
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
     * @brief Check if the snake has collided with the map boundaries or itself.
     * 
     * Determines whether the snake's head position is outside the map boundaries
     * or collides with any part of the snake's body.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map boundaries.
     * @return true if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food.
     * 
     * Determines whether the snake's head position matches the food position.
     * 
     * @param snake The snake entity.
     * @param food The food entity.
     * @return true if food was consumed, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     * 
     * This method handles the logic for updating the game state after each move,
     * including growing the snake when food is consumed and checking for game over conditions.
     * 
     * @param snake The snake entity to update.
     * @param food The food entity to update.
     * @param map The game map.
     * @return true if the game should continue, false if the game is over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members required for this implementation
};

#endif // RULES_H