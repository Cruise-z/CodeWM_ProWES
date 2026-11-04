#include "Game.h"
#include <iostream>

Game::Game() = default;

void Game::run() {
    // Initialize game components
    snake_.Move(Direction::RIGHT);  // Start moving right
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.Draw();
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, food_)) {
            break;  // End game on collision
        }
        
        // Check if food is consumed
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();  // Grow the snake
            food_.Generate();  // Generate new food
        }
        
        // Small delay to control game speed
        usleep(500000);  // 0.5 seconds
    }
}