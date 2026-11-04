#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(map_),
      food_(map_),
      map_(10, 10),  // Default map size
      rules_(map_) {
    // Initialize game state
    food_.generate();
}

void Game::run() {
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Update game state
        std::uint32_t score = 0;
        if (!rules_.updateGameState(snake_, food_, score)) {
            std::cout << "Game Over! Final Score: " << score << std::endl;
            break;
        }
        
        // Render game (in a real implementation, this would draw to screen)
        std::cout << "Snake length: " << snake_.getSegments().size() << std::endl;
        
        // For demo purposes, we'll just move the snake up once
        // In a real game, this would be driven by user input
        snake_.move(Direction::UP);
        
        // Generate new food occasionally
        if (!food_.isActive()) {
            food_.generate();
        }
        
        // Break after a few iterations for demo
        static int iteration = 0;
        if (++iteration > 5) {
            break;
        }
    }
}