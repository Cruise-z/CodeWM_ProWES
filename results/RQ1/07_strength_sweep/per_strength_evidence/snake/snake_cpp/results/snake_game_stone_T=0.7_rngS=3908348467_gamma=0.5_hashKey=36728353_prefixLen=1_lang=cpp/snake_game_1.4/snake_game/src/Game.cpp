#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(map_),
      food_(map_),
      map_(10, 10),  // Default map size
      rules_() {
}

Game::~Game() = default;

void Game::run() {
    // Initialize game state
    food_.generate(map_);
    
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
        snake_.getBody(); // This might be used for drawing
        food_.getPosition(); // This might be used for drawing
        
        // Process user input (simplified for this example)
        // In a real implementation, this would read keyboard input
        
        // Update game state
        snake_.move(Direction::RIGHT); // Default movement for demo
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_);
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this would use proper timing
        // For now, we'll just sleep for a bit
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}