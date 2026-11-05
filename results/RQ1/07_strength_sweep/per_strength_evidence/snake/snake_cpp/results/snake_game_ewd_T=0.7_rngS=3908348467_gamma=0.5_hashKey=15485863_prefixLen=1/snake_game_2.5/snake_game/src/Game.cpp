#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {
    // Initialize food position
    food_.generate(map_, snake_);
}

void Game::run() {
    // Main game loop
    while (true) {
        // Draw the game state
        map_.draw();
        snake_.getSegments(); // Access segments to ensure they're updated
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_, snake_);
        }
        
        // Move the snake
        // In a real implementation, this would be controlled by input
        snake_.move(Direction::RIGHT);
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed (for demonstration purposes)
        // In a real game, this would be handled by a proper game loop timing mechanism
        // usleep(500000); // 0.5 second delay
    }
}