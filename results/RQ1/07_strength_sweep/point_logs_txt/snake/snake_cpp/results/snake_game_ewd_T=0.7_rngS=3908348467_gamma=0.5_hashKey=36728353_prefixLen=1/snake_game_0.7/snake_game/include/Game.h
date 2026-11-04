#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/// @brief Main game orchestration class
class Game {
public:
    /// @brief Construct a new Game object
    Game();

    /// @brief Run the main game loop
    void run();

private:
    Snake snake_;      ///< The snake entity
    Food food_;        ///< The food entity
    Map map_;          ///< The game map
    Rules rules_;      ///< The game rules
};

#endif // GAME_H