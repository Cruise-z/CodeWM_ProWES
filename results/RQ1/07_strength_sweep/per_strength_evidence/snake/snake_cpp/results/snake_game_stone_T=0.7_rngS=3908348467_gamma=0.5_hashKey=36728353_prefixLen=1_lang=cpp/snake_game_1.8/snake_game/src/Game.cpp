#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(3),  // Initialize snake with default length of 3
      food_(),
      map_(20, 20),  // Default map size 20x20
      rules_() {
}

Game::~Game() = default;

void Game::run() {
    // Main game loop
    while (true) {
        // Draw the current state of the game
        map_.draw();
        snake_.getBody();  // Access snake body for display
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake hit the wall." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();  // Grow the snake
            food_.consume();  // Mark food as consumed
            
            // Generate new food at a random location
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Move the snake
        snake_.move(snake_.getDirection());
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Simple delay to control game speed
        // In a real implementation, this might be replaced with proper timing
        // For now, we'll just continue the loop
    }
}