#ifndef GAME_H
#define GAME_H

#include <memory>
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/**
 * @brief Orchestrates the game lifecycle by managing the snake, food, map, and rules.
 * 
 * The Game class serves as the central coordinator for the snake game, handling
 * the main game loop and coordinating interactions between game entities.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance with default settings.
     * 
     * Initializes the game components including snake, food, map, and rules
     * with their default configurations.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which includes updating game state, handling
     * user input, rendering the game, and checking for game over conditions.
     * 
     * @throws std::exception if an error occurs during game execution.
     */
    void run();

private:
    /** @brief The snake entity in the game */
    Snake snake_;
    
    /** @brief The food item in the game */
    Food food_;
    
    /** @brief The game map defining boundaries and layout */
    Map map_;
    
    /** @brief The game rules engine for collision detection and state management */
    Rules rules_;
};

#endif // GAME_H