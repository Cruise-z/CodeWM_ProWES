#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(10, 10),
      rules_() {
    // Initialize food at a valid position
    food_.generate(map_, snake_);
}

void Game::run() {
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the map
        map_.draw();
        
        // Draw the snake
        std::cout << "Snake body: ";
        for (const auto& segment : snake_.getBody()) {
            std::cout << "(" << segment.x << "," << segment.y << ") ";
        }
        std::cout << std::endl;
        
        // Draw the food
        std::cout << "Food position: (" << food_.getPosition().x << "," << food_.getPosition().y << ")" << std::endl;
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (food_.isConsumed(snake_)) {
            // Consume the food
            food_.consume();
            
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_, snake_);
        }
        
        // Move the snake
        snake_.move();
        
        // Small delay to make the game visible
        // In a real implementation, this might be replaced by proper timing
        for (volatile int i = 0; i < 10000000; ++i) {}
    }
}