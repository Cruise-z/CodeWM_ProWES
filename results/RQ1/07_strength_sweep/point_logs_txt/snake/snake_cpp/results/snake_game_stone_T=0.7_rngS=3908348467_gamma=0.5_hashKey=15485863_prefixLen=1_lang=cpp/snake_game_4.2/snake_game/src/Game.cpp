#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(std::make_unique<Snake>()),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>(10, 10)),
      rules_(std::make_unique<Rules>()) {
    // Initialize food position
    food_->generate(map_->getWidth(), map_->getHeight());
}

void Game::run() {
    // Main game loop
    while (true) {
        // Move the snake
        snake_->move(Direction::RIGHT); // Default direction, in a real game this would be controlled by input
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_)) {
            std::cout << "Game Over! Snake hit the boundary." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            // Grow the snake
            snake_->grow();
            
            // Generate new food
            food_->generate(map_->getWidth(), map_->getHeight());
        }
        
        // Update game state
        rules_->updateGameState(*snake_, *food_, *map_);
        
        // Draw the map (this is a placeholder for actual rendering)
        map_->draw();
        
        // Simple delay to slow down the game loop for visibility
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
}