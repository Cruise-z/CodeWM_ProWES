#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(map_),
      food_(map_),
      rules_(map_) {
    // Initialize game state
    food_.generate();
}

void Game::run() {
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Move snake
        snake_.move(Direction::RIGHT);  // Default movement, would be controlled by input in real game
        
        // Check for collisions
        if (rules_.checkCollision(snake_)) {
            std::cout << "Game Over! Snake collided." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow snake
            snake_.grow();
            
            // Generate new food
            food_.generate();
            
            std::cout << "Food consumed! Snake grew." << std::endl;
        }
        
        // Update game state
        std::uint32_t score = 0;  // In a real game this would be tracked
        if (!rules_.updateGameState(snake_, food_, score)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Draw game state (in a real implementation this would update the UI)
        map_.isValidPosition(0, 0);  // Placeholder to satisfy compiler
        
        // Small delay to control game speed
        // In a real game this would be replaced with proper timing
        break;  // For demo purposes, just run once
    }
}