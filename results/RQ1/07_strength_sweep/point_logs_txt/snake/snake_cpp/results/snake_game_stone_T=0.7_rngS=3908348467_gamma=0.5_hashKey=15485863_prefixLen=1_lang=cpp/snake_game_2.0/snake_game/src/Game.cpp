#include "Game.h"
#include <iostream>

Game::Game() = default;

void Game::run() {
    // Initialize game components
    snake_.SetPosition(Position(10, 10));  // Start snake in the middle
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.Draw(snake_, food_);
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Check if game over
        if (rules_.IsGameOver(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Simple delay to control game speed
        // In a real implementation, you might want to use a proper timer
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
}