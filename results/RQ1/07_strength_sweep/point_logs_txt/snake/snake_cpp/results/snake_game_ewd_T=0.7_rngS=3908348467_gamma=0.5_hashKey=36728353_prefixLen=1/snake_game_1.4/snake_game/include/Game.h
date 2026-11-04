#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

/**
 * @brief Main game orchestration class
 * 
 * This class manages the overall game lifecycle, coordinating
 * between the snake, food, map, and rules components.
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
     * This method orchestrates the game flow by calling
     * the appropriate methods on the game components.
     */
    void run();

private:
    Snake snake_;        ///< The game's snake entity
    Food food_;          ///< The game's food entity
    Map map_;            ///< The game's map/boundary
    Rules rules_;        ///< The game rules engine
};

#endif // GAME_H