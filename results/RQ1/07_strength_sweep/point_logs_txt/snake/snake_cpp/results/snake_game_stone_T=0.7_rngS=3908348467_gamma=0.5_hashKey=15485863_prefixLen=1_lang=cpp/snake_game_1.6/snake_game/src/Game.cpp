#include "Game.h"
#include <iostream>

Game::Game() = default;

void Game::run() {
    // Initialize game components
    snake_.SetPosition({0, 0});
    food_.Generate({10, 10});
    
    // Main game loop
    while (true) {
        // Draw the game state
        map_.Draw();
        
        // Process user input (simplified for this example)
        // In a real implementation, this would handle actual input
        
        // Move the snake
        snake_.Move(Direction::RIGHT);
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            // Generate new food at random location
            food_.Generate({5, 5}); // Simplified - in reality this would be random
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        // std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}