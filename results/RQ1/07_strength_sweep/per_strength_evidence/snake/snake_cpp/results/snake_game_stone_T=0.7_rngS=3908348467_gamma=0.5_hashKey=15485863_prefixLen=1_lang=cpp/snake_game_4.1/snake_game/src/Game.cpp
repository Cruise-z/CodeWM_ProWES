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
        // Draw the game state
        map_->draw();
        
        // Move the snake
        snake_->move(Direction::RIGHT); // Default movement, in a real game this would be controlled by input
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            // Consume the food
            food_->consume();
            
            // Grow the snake
            snake_->grow();
            
            // Generate new food
            food_->generate(map_->getWidth(), map_->getHeight());
        }
        
        // Update game state
        rules_->updateGameState(*snake_, *food_, *map_);
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
}