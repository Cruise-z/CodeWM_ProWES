#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Defines the game rules and state transition logic.
 * 
 * The Rules class encapsulates all the game logic including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the boundaries.
     * 
     * Evaluates whether the snake's head position is within the map boundaries
     * and not colliding with its own body segments.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check boundaries against
     * @return True if a collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * Determines if the snake's head position matches the food position.
     * 
     * @param snake The snake to check
     * @param food The food to check
     * @return True if the food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Handles state transitions such as growing the snake after food consumption
     * and checking for game over conditions.
     * 
     * @param snake The snake whose state needs updating
     * @param food The food whose state needs updating
     * @param map The game map
     * @return True if the game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Flag to track if the game is currently running
    bool is_game_over_;
};

#endif // RULES_H