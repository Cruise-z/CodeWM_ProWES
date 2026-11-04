#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/**
 * @brief Construct a new Game object.
 * 
 * Initializes the game components including snake, food, map, and rules.
 */
Game::Game()
    : snake_(Snake()),
      food_(Food()),
      map_(Map()),
      rules_(Rules()) {
}

/**
 * @brief Run the main game loop.
 * 
 * This method orchestrates the game execution, calling the appropriate
 * methods on the game components to update the game state and handle events.
 */
void Game::run() {
    // Generate initial food
    food_.generate(map_);
    
    // Main game loop
    while (true) {
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            break; // Game over
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            break; // Game over
        }
    }
}