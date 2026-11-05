#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

/**
 * @brief Orchestrates the game lifecycle by managing the snake, food, map, and rules.
 * 
 * The Game class serves as the central coordinator for the snake game, handling
 * the main game loop, updating game state, and managing interactions between
 * the various game entities.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance with default settings.
     * 
     * Initializes the game components including snake, food, map, and rules
     * with default parameters.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * This method executes the primary game logic loop, which includes:
     * - Processing user input
     * - Updating game state
     * - Rendering the game display
     * - Checking for game over conditions
     * 
     * The loop continues until the game is over.
     */
    void run();

private:
    /** @brief The snake entity in the game */
    Snake snake_;
    
    /** @brief The food item in the game */
    Food food_;
    
    /** @brief The game map defining boundaries */
    Map map_;
    
    /** @brief The rules engine for game logic */
    Rules rules_;
};

#endif // GAME_H