#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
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
        
        // Draw the map
        map_.draw();
        
        // Draw the snake
        // Note: In a real implementation, this would draw the snake on the map
        
        // Draw the food
        // Note: In a real implementation, this would draw the food on the map
        
        // Check for collisions
        if (rules_.checkBoundaryCollision(snake_, map_) || 
            rules_.checkSelfCollision(snake_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check if food is eaten
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Move the snake
        snake_.move(Direction::UP); // Placeholder for actual input handling
        
        // Small delay to control game speed
        // In a real implementation, this would use proper timing
        #ifdef _WIN32
            Sleep(500); // Windows sleep in milliseconds
        #else
            usleep(500000); // Linux sleep in microseconds
        #endif
    }
}