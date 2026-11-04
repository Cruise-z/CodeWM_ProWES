#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(Point(10, 10))
    , food_()
    , map_(20, 20)
    , rules_() {
    // Initialize food position
    food_.generate(snake_, map_);
}

void Game::run() {
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Move snake
        snake_.move(Direction::RIGHT);
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with wall or itself." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow snake
            snake_.grow();
            
            // Generate new food
            food_.generate(snake_, map_);
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Draw game state (in a real implementation, this would render to screen)
        std::cout << "Snake head position: (" << snake_.getHeadPosition().x 
                  << ", " << snake_.getHeadPosition().y << ")" << std::endl;
        std::cout << "Food position: (" << food_.getPosition().x 
                  << ", " << food_.getPosition().y << ")" << std::endl;
        
        // Small delay to make the game visible
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 10000000; ++i) {}
    }
}