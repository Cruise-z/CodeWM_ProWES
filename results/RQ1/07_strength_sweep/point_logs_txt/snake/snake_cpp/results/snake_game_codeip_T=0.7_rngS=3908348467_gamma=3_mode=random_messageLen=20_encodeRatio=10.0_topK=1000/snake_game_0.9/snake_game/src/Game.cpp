#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {
    // Initialize game state
    food_.generate();
}

void Game::run() {
    // Simple game loop for demonstration
    // In a real implementation, this would handle input, update, and render cycles
    
    // For now, just demonstrate that components work together
    std::cout << "Game started!" << std::endl;
    
    // Check initial state
    rules_.updateGameState(snake_, food_, map_);
    
    // Move snake once
    snake_.move();
    
    // Check if food was consumed
    if (rules_.checkFoodConsumption(snake_, food_)) {
        snake_.grow();
        food_.consume();
        food_.generate();
    }
    
    // Check for collisions
    if (rules_.checkCollision(snake_, map_)) {
        std::cout << "Game Over! Collision detected." << std::endl;
        return;
    }
    
    // Draw the map (placeholder for actual rendering)
    map_.draw();
    
    std::cout << "Game ended." << std::endl;
}