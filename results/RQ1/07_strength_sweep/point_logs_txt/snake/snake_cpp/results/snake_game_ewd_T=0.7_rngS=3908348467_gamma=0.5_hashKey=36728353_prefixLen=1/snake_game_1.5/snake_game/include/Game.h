#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game lifecycle by coordinating all game components.
 * 
 * The Game class serves as the central coordinator, managing the interaction
 * between the Snake, Food, Map, and Rules components to drive the game state
 * forward according to defined rules.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object.
     * 
     * Initializes all game components including Snake, Food, Map, and Rules.
     */
    Game();

    /**
     * @brief Run the main game loop.
     * 
     * Executes the game lifecycle, handling input, updating game state,
     * checking collisions, and rendering the game display until the game ends.
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the game's snake entity
    Food& food_;        ///< Reference to the game's food entity  
    Map& map_;          ///< Reference to the game's map boundary
    Rules& rules_;      ///< Reference to the game's rule enforcement system
};

#endif // GAME_H