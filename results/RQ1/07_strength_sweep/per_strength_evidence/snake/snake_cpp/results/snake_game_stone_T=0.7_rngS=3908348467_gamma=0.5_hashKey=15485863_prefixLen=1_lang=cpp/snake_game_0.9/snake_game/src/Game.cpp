#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(), food_(), map_(), rules_() {}

void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight(), snake_.getPositions());
    
    // Main game loop
    while (true) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.draw(); // Assuming Snake has a draw method
        food_.draw();  // Assuming Food has a draw method
        
        // Move the snake
        if (!snake_.move()) {
            std::cout << "Game Over! Snake collided with itself or boundary." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_.getWidth(), map_.getHeight(), snake_.getPositions());
        }
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Small delay to control game speed
        #ifdef _WIN32
            Sleep(500); // Windows sleep in milliseconds
        #else
            usleep(500000); // Linux sleep in microseconds
        #endif
    }
}