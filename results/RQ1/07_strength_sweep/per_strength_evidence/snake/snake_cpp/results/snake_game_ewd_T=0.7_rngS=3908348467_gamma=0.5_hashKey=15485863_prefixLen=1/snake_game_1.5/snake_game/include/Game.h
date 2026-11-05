#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game loop and coordinates all game components.
 * 
 * The Game class manages the overall game flow, including initializing
 * components, running the main game loop, and handling game state transitions.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components with default values.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which includes:
     * - Processing user input
     * - Updating game state
     * - Rendering the game
     * - Checking for game over conditions
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the snake entity
    Food& food_;        ///< Reference to the food entity  
    Map& map_;          ///< Reference to the game map
    Rules& rules_;      ///< Reference to the game rules
};

#endif // GAME_H