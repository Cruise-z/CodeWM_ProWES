#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

/**
 * @brief Main game orchestration class that manages the game lifecycle
 * 
 * This class coordinates between all game components including:
 * - Snake movement and growth
 * - Food generation and consumption
 * - Game map boundaries
 * - Game rules and state transitions
 */
class Game {
public:
    /**
     * @brief Construct a new Game object
     * 
     * Initializes all game components with default settings
     */
    Game();

    /**
     * @brief Run the main game loop
     * 
     * Executes the game lifecycle including:
     * - Processing user input
     * - Updating game state
     * - Rendering the game
     * - Checking game over conditions
     */
    void run();

private:
    /** @brief The snake entity in the game */
    Snake snake_;
    
    /** @brief The food item in the game */
    Food food_;
    
    /** @brief The game map with boundaries */
    Map map_;
    
    /** @brief Game rules manager */
    Rules rules_;
};

#endif // GAME_H