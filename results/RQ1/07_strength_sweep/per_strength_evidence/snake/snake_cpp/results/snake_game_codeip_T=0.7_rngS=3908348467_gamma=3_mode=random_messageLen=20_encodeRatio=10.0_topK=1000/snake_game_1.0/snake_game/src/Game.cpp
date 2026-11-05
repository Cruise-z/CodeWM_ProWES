#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {
    // Initialize game state
    food_.generate({10, 10});  // Place initial food
}

void Game::run() {
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw game elements
        map_.draw();
        snake_.getPosition();  // Access snake position for drawing
        food_.getPosition();   // Access food position for drawing
        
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
        
        // Move snake (in a real implementation, this would be based on input)
        snake_.move({0, 1});  // Move down for demonstration
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}