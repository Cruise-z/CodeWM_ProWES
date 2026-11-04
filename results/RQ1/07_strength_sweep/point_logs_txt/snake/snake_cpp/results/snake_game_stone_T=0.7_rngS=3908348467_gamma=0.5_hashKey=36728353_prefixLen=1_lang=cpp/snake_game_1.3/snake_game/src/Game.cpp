#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(), food_(), map_(), rules_() {}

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
        snake_.getBody(); // Access body to show current state
        food_.getPosition(); // Access food position to show current state
        
        // Check for collisions or food consumption
        if (rules_.checkBoundaryCollision(snake_, map_)) {
            std::cout << "Game Over! Snake hit the boundary." << std::endl;
            break;
        }
        
        if (rules_.checkSelfCollision(snake_)) {
            std::cout << "Game Over! Snake collided with itself." << std::endl;
            break;
        }
        
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_);
        }
        
        // Move the snake
        snake_.move(Direction::RIGHT); // Default movement for demo
        
        // Small delay to control game speed
        // In a real implementation, this might be replaced with proper timing
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
}