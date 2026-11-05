#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * This class encapsulates all the business logic for the game rules,
 * including collision detection, food consumption, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Default constructor for Rules.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries.
     * 
     * @param snake The snake to check for boundary collisions.
     * @param map The game map to check against.
     * @return True if the snake has collided with the map boundaries, false otherwise.
     */
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @param snake The snake to check for self-collisions.
     * @return True if the snake has collided with itself, false otherwise.
     */
    bool checkSelfCollision(const Snake& snake) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake to check for food consumption.
     * @param food The food to check against.
     * @return True if the snake's head is at the same position as the food, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method should be called after each game tick to update the game state
     * according to the defined rules.
     * 
     * @param snake The snake whose state needs to be updated.
     * @param food The food whose state needs to be updated.
     * @param map The game map for boundary checks.
     * @return True if the game should continue, false if the game is over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /**
     * @brief Flag indicating if the game is currently running.
     */
    bool game_running_;
};

#endif // RULES_H