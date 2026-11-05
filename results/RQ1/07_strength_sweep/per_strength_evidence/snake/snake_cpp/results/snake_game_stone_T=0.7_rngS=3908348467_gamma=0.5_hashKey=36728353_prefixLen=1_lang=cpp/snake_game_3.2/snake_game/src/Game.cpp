#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object.
 * 
 * Initializes the game components including snake, food, map, and rules.
 */
Game::Game()
    : snake_(Snake{})
    , food_(Food{})
    , map_(Map{10, 10})
    , rules_(Rules{}) {
}

/**
 * @brief Run the main game loop.
 * 
 * This method orchestrates the game execution, calling the appropriate
 * methods on the game components to update the game state and handle events.
 */
void Game::run() {
    // Initialize game state
    food_.generate(map_);
    
    bool game_running = true;
    while (game_running) {
        // In a real implementation, this would handle input, rendering, etc.
        // For this exercise, we'll just demonstrate the orchestration
        
        // Move the snake
        snake_.move(Direction::RIGHT); // Simplified for this example
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            game_running = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Update game state
        game_running = rules_.updateGameState(snake_, food_, map_);
    }
}