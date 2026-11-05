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
     * Initializes all game components with their default settings.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which includes updating game state,
     * handling user input, rendering the game, and checking game rules.
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the game's snake entity
    Food& food_;        ///< Reference to the game's food entity
    Map& map_;          ///< Reference to the game's map
    Rules& rules_;      ///< Reference to the game's rule engine
    
    static constexpr int DEFAULT_WIDTH = 20;    ///< Default map width
    static constexpr int DEFAULT_HEIGHT = 20;   ///< Default map height
};

#endif // GAME_H