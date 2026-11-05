#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game loop and coordinates all game components.
 * 
 * The Game class manages the overall game state and delegates tasks to
 * specialized components like Snake, Food, Map, and Rules.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components with default settings.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * This method controls the flow of the game, calling appropriate
     * methods on game components to update state and handle user input.
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the game's snake entity
    Food& food_;        ///< Reference to the game's food entity  
    Map& map_;          ///< Reference to the game's map
    Rules& rules_;      ///< Reference to the game's rule engine
};

#endif // GAME_H