#include "Game.h"
#include <iostream>
#include <thread>
#include <chrono>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {
    // Initialize food at a random position
    food_.generate(map_);
}

void Game::run() {
    std::cout << "Snake Game Started!" << std::endl;
    std::cout << "Use WASD keys to control the snake." << std::endl;
    std::cout << "Press 'q' to quit." << std::endl;
    
    // Initial display
    map_.draw(snake_, food_);
    
    while (true) {
        // Move snake
        snake_.move(Direction::UP); // Default direction, would be controlled by input in real game
        
        // Check for collisions
        if (rules_.checkBoundaryCollision(snake_, map_) || 
            rules_.checkSelfCollision(snake_)) {
            std::cout << "Game Over! Snake collided." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Display updated game state
        map_.draw(snake_, food_);
        
        // Small delay to make the game visible
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}