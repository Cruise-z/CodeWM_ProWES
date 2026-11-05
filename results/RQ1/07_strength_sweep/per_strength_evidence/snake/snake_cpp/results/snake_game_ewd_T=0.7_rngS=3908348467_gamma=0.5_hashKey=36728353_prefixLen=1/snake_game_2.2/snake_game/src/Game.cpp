#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game object.
 */
Game::Game()
    : snake_(Snake{})
    , food_(Food{})
    , map_(Map{20, 20})
    , rules_(Rules{}) {
}

/**
 * @brief Runs the main game loop.
 */
void Game::run() {
    // Initialize game state
    food_.generate(map_.getWidth(), map_.getHeight(), snake_);
    
    while (true) {
        // Draw the game state
        map_.draw();
        snake_.move(Direction::RIGHT); // Placeholder for actual input handling
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_.getWidth(), map_.getHeight(), snake_);
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Simple delay to control game speed
        // In a real implementation, this would use a proper timing mechanism
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
}