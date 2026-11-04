#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(Point(10, 10)),  // Start snake in the middle of the map
      food_(),
      map_(20, 20),           // Default 20x20 map
      rules_() {
    // Initialize food at a random position
    food_.generate(map_);
}

void Game::run() {
    std::cout << "Starting Snake Game..." << std::endl;
    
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
        
        // Move the snake
        snake_.move(Direction::RIGHT);  // Simple movement for demo
        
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
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay for visibility
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}