#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(std::make_pair(5, 5)),
      food_(),
      map_(10, 10),
      rules_() {
    // Initialize food position
    food_.generate(map_);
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
        
        // Draw the game state
        map_.draw();
        snake_.getBody(); // Access to show body segments
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Check if food is eaten
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Move the snake (in a real game this would be controlled by user input)
        // For simplicity, we'll just move it right each time
        snake_.move(Direction::RIGHT);
        
        // Small delay to make the game visible
        // In a real implementation, this would be replaced with proper timing
        #ifdef _WIN32
            Sleep(500); // Windows sleep in milliseconds
        #else
            usleep(500000); // Linux sleep in microseconds
        #endif
    }
}