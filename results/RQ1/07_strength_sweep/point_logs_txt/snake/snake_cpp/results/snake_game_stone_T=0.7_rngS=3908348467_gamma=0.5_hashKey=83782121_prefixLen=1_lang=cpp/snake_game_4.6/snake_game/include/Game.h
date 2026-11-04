#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Main game orchestration class
 * 
 * This class coordinates all game components including Snake, Food, Map, and Rules
 * to manage the game lifecycle and state transitions.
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
     * This method orchestrates the game flow by calling appropriate methods
     * on game components in the correct sequence.
     */
    void run();

private:
    Snake& snake_;      ///< Reference to the snake entity
    Food& food_;        ///< Reference to the food entity
    Map& map_;          ///< Reference to the game map
    Rules& rules_;      ///< Reference to the game rules
};

#endif // GAME_H