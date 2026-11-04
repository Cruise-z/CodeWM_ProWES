#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game lifecycle by coordinating all game components.
 * 
 * The Game class manages the overall flow of the snake game, including:
 * - Initializing game components
 * - Running the main game loop
 * - Handling game state transitions
 * - Coordinating interactions between snake, food, map, and rules
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components including snake, food, map, and rules.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game lifecycle including:
     * - Processing input
     * - Updating game state
     * - Rendering the game
     * - Checking for game over conditions
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the game's snake entity
    Food& food_;        ///< Reference to the game's food entity  
    Map& map_;          ///< Reference to the game's map entity
    Rules& rules_;      ///< Reference to the game's rules engine
};

#endif // GAME_H