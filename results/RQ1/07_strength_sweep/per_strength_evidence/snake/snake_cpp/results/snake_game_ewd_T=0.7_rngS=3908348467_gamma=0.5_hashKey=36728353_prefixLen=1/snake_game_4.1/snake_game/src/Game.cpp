#include "Game.h"
#include <iostream>
#include <thread>
#include <chrono>

Game::Game()
    : snake_(map_),
      food_(map_),
      rules_(map_) {
    // Initialize game state
    food_.generate();
}

void Game::run() {
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Process user input (in a real implementation, this would be handled by an input system)
        // For now, we'll just move the snake in a fixed pattern for demonstration
        
        // Move the snake
        snake_.move(Direction::RIGHT);
        
        // Check for collisions
        if (rules_.checkCollision(snake_)) {
            std::cout << "Game Over! Snake collided." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate();
        }
        
        // Update game state
        std::uint32_t score = 0; // In a real implementation, this would be tracked
        rules_.updateGameState(snake_, food_, score);
        
        // Display the current state (in a real implementation, this would be handled by a renderer)
        std::cout << "Snake length: " << snake_.getSegments().size() << std::endl;
        std::cout << "Food position: (" << food_.getPosition().x << ", " << food_.getPosition().y << ")" << std::endl;
        
        // Small delay to make the game visible
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}