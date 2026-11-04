#include "Game.h"
#include <iostream>

Game::Game() = default;

void Game::run() {
    // Initialize game components
    snake_.Move(Direction::RIGHT);  // Start moving right
    
    // Main game loop
    while (true) {
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with wall or itself." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Generate();
        }
        
        // Draw the current state
        map_.Draw();
        std::cout << "Snake length: " << snake_.GetBody().size() << std::endl;
        
        // Simple delay for demonstration (in a real game this would be replaced by proper timing)
        // For now, just break after one iteration to prevent infinite loop in this simple test
        break;
    }
}