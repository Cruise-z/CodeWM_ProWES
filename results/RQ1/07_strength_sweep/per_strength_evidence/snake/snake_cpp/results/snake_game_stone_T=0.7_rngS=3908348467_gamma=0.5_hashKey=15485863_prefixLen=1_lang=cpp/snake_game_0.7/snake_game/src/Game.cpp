#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(), food_(), map_(), rules_() {}

void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight(), snake_.getPositions());
    
    while (true) {
        // Clear screen (platform dependent)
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
        if (rules_.checkBoundaryCollision(snake_, map_) || 
            rules_.checkSelfCollision(snake_)) {
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Small delay to control game speed
        // In a real implementation, this might be replaced with proper timing
        // For now, we'll just pause briefly
        #ifdef _WIN32
            Sleep(100); // Windows sleep in milliseconds
        #else
            usleep(100000); // Linux sleep in microseconds
        #endif
    }
}