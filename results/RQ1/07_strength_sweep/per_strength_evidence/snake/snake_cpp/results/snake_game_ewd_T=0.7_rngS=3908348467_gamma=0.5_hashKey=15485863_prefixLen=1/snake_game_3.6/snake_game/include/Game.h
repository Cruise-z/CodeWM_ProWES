#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Main game orchestrator class
 * 
 * This class coordinates all game components including the snake,
 * food, game map, and game rules. It manages the game loop and
 * overall game state.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object
     */
    Game();

    /**
     * @brief Run the main game loop
     * 
     * This method executes the primary game loop which handles
     * snake movement, food generation, collision detection, and
     * game state updates.
     */
    void run();

private:
    Snake* snake_;    ///< Pointer to the snake object
    Food* food_;      ///< Pointer to the food object
    Map* map_;        ///< Pointer to the game map
    Rules* rules_;    ///< Pointer to the game rules object
};

#endif // GAME_H