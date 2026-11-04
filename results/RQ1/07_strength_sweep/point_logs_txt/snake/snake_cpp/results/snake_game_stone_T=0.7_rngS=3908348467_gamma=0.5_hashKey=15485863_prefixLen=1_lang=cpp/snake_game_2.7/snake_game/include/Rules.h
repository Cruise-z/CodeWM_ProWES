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
     * @param snake The snake entity to check for collisions.
     * @param map The game map to check against.
     * @return True if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake entity.
     * @param food The food entity.
     * @return True if the snake's head position matches the food position, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on the current snake and food positions.
     * 
     * This method handles the logic for snake growth when food is consumed
     * and marks the food as consumed.
     * 
     * @param snake The snake entity.
     * @param food The food entity.
     * @param map The game map.
     * @return True if the game state was updated successfully, false otherwise.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members required for this implementation
};

#endif // RULES_H