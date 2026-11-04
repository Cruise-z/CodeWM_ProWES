#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(map_),
      food_(map_),
      map_(10, 10),  // Default map size
      rules_() {
    // Initialize game state
    food_.generate();
}

void Game::run() {
    // Simple game loop for demonstration
    // In a real implementation, this would be more sophisticated
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Initial draw
    map_.draw();
    std::cout << "Snake position: (" << snake_.getPosition().x << ", " << snake_.getPosition().y << ")" << std::endl;
    std::cout << "Food position: (" << food_.getPosition().x << ", " << food_.getPosition().y << ")" << std::endl;
    
    // Basic game logic simulation
    // Move snake
    snake_.move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.checkCollision(snake_, map_)) {
        std::cout << "Game Over! Snake collided." << std::endl;
        return;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
        snake_.grow();
        food_.consume();
        food_.generate();
        std::cout << "Food consumed! Snake grew." << std::endl;
    }
    
    // Draw updated state
    map_.draw();
    std::cout << "Snake position: (" << snake_.getPosition().x << ", " << snake_.getPosition().y << ")" << std::endl;
    std::cout << "Food position: (" << food_.getPosition().x << ", " << food_.getPosition().y << ")" << std::endl;
    
    std::cout << "Game ended." << std::endl;
}