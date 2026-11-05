#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

/**
 * @brief Main game orchestrator class
 * 
 * This class manages the overall game flow, coordinates between
 * different game components (snake, food, map, rules) and controls
 * the game lifecycle.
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
     * This method orchestrates the game execution by:
     * 1. Updating snake position
     * 2. Checking for collisions
     * 3. Checking for food consumption
     * 4. Generating new food when needed
     * 5. Updating game state
     */
    void run();

private:
    Snake snake_;           ///< The game snake entity
    Food food_;             ///< The food item in the game
    Map map_;               ///< The game map/boundary
    Rules rules_;           ///< Game rules and state management
};

#endif // GAME_H