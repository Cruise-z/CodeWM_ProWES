#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_() {
    // Initialize snake in the center of the map
    Position initial_pos = {map_.getWidth() / 2, map_.getHeight() / 2};
    snake_.setPosition(initial_pos);
    
    // Generate initial food
    food_.generate(map_);
}

void Game::run() {
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Draw the current state
        map_.draw();
        snake_.getHeadPosition();  // Just to ensure we're accessing the head
        
        // Move the snake
        // In a real implementation, this would be driven by user input
        snake_.move(Direction::RIGHT);  // Placeholder direction
        
        // Check for collisions
        if (rules_.checkBoundaryCollision(snake_, map_) || 
            rules_.checkSelfCollision(snake_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check if food was eaten
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_, *this)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Brief pause to make the game visible
        // In a real implementation, this would be replaced with proper timing
        // For now, just a simple delay
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
}