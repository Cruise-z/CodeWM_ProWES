#include "Game.h"
#include <iostream>
#include <chrono>
#include <thread>

Game::Game()
    : snake_(),
      food_(),
      map_(10, 10),  // Default 10x10 map
      rules_() {
}

void Game::run() {
    // Initialize game state
    auto foodPos = food_.generate(map_);
    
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
        snake_.draw();
        food_.draw();
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Brief pause to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}