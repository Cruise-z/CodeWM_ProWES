#include "Game.h"
#include <iostream>

Game::Game() = default;

void Game::run() {
    // Initialize game components
    snake_.Move();
    food_.Generate(map_);
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.Draw();
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Generate(map_);
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this might use sleep or a timer
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
}