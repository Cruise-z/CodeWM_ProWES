#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/// @brief Main game orchestration class
/// This class coordinates all game components and manages the game lifecycle
class Game {
public:
    /// @brief Construct a new Game object
    Game();

    /// @brief Run the main game loop
    /// This method orchestrates the game flow by calling the appropriate methods
    /// on the game components in the correct order
    void run();

private:
    /// @brief Snake entity representing the player's snake
    Snake snake_;

    /// @brief Food entity representing the food items in the game
    Food food_;

    /// @brief Map entity representing the game board boundaries
    Map map_;

    /// @brief Rules entity managing game logic and state transitions
    Rules rules_;
};

#endif // GAME_H