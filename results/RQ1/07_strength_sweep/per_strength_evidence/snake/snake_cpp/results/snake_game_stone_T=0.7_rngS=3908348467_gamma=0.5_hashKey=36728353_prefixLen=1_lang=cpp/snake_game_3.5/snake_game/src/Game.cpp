#include "Game.h"
#include <iostream>
#include <thread>
#include <chrono>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_() {
    // Initialize game state
    food_.generate(map_);
}

void Game::run() {
    std::cout << "Starting Snake Game..." << std::endl;
    std::cout << "Use WASD keys to control the snake." << std::endl;
    std::cout << "Press 'q' to quit." << std::endl;
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw(snake_, food_);
        
        // Check game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Brief pause to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}