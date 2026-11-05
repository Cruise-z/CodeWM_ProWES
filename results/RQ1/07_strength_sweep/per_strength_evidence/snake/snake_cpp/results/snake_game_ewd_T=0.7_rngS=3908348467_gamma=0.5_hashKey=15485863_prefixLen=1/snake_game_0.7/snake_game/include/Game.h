#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game loop and coordinates all game components.
 * 
 * The Game class manages the overall flow of the snake game, including
 * initializing components, running the main game loop, and handling
 * state transitions.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game object.
     * 
     * Initializes all game components including Snake, Food, Map, and Rules.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which includes updating game state,
     * handling input, rendering, and checking game conditions.
     */
    void run();

private:
    Snake& snake_;   ///< Reference to the game's snake entity
    Food& food_;     ///< Reference to the game's food entity
    Map& map_;       ///< Reference to the game's map/entity
    Rules& rules_;   ///< Reference to the game's rules engine
};

#endif // GAME_H