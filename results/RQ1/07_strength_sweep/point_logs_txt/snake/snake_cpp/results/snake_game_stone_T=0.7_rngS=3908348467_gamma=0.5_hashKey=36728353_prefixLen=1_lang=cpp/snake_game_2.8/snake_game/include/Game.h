#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game logic by managing the snake, food, map, and rules.
 * 
 * The Game class serves as the central coordinator for the snake game,
 * handling the game lifecycle and coordinating between the various domain entities.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object.
     * 
     * Initializes the game components including snake, food, map, and rules.
     */
    Game();

    /**
     * @brief Run the main game loop.
     * 
     * This method orchestrates the game execution, calling the appropriate
     * methods on the game components to update the game state and handle events.
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the snake entity
    Food& food_;        ///< Reference to the food entity
    Map& map_;          ///< Reference to the game map
    Rules& rules_;      ///< Reference to the game rules
};

#endif // GAME_H