#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * This class encapsulates the core game logic including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions.
     * @param map The game map to check against.
     * @return true if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake to check.
     * @param food The food to check.
     * @return true if the snake's head is at the same position as the food, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on the current snake position and food status.
     * 
     * This method handles the logic for snake growth when food is consumed
     * and potentially other state changes.
     * 
     * @param snake The snake whose state may change.
     * @param food The food that may have been consumed.
     * @param map The game map for boundary checking.
     * @return true if the game state was updated successfully, false otherwise.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// Flag to track if the game is currently running
    bool game_running_;
};

#endif // RULES_H