#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_() {
}

void Game::run() {
    // Initialize game state
    snake_.setPosition({10, 10});  // Start snake in center
    snake_.setDirection(Direction::RIGHT);
    
    // Generate initial food
    food_.generate({15, 15});
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            
            // Generate new food at random position
            // In a real implementation, this would be more sophisticated
            food_.generate({5, 5});
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
}