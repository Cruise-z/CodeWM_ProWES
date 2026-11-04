#include "Game.h"
#include <iostream>
#include <thread>
#include <chrono>

Game::Game()
    : snake_(map_),
      food_(map_),
      rules_(map_) {
    // Initialize food at a random position
    food_.generate();
}

void Game::run() {
    std::cout << "Snake Game Started!" << std::endl;
    std::cout << "Use WASD keys to control the snake." << std::endl;
    std::cout << "Press 'q' to quit." << std::endl;
    
    bool game_over = false;
    std::uint32_t score = 0;
    
    while (!game_over) {
        // Clear screen (simple approach)
        std::cout << "\033[2J\033[1;1H";
        
        // Draw the map and game elements
        map_.draw();
        snake_.draw();
        food_.draw();
        
        // Display score
        std::cout << "Score: " << score << std::endl;
        
        // Process user input (simplified version)
        // In a real implementation, this would involve actual input handling
        std::cout << "Press any key to continue..." << std::endl;
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Move snake
        snake_.move(Direction::RIGHT); // Simplified - in real game this would be from user input
        
        // Check for collisions
        if (rules_.checkCollision(snake_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate();
            score += 10;
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, score, game_over);
    }
    
    std::cout << "Game Over! Final Score: " << score << std::endl;
}