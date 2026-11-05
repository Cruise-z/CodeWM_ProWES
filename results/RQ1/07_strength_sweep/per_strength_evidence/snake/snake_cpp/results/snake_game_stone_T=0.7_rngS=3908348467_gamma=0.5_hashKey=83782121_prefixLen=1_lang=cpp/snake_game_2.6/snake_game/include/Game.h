#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game by managing the snake, food, map, and rules.
 * 
 * The Game class is responsible for the overall game lifecycle, including
 * initializing game components, running the main game loop, and handling
 * state transitions based on game rules.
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
     * Executes the game loop which handles input, updates game state,
     * checks collisions, and renders the game.
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the game's snake entity
    Food& food_;        ///< Reference to the game's food entity
    Map& map_;          ///< Reference to the game's map entity
    Rules& rules_;      ///< Reference to the game's rules engine
};

#endif // GAME_H