#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(10, 10),
      rules_(),
      game_over_(false),
      score_(0) {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight());
}

void Game::run() {
    // Main game loop
    while (!game_over_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.getBody(); // Accessing body to demonstrate usage
        food_.getPosition(); // Accessing food position to demonstrate usage
        
        // Process user input (simplified for this example)
        // In a real implementation, this would handle keyboard input
        
        // Move the snake
        snake_.move(Direction::RIGHT); // Default movement for demo
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            game_over_ = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            score_ += 10;
            food_.consume();
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_, game_over_, score_);
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        #ifdef _WIN32
            Sleep(100); // Windows sleep in milliseconds
        #else
            usleep(100000); // Linux sleep in microseconds
        #endif
    }
    
    // Display game over message
    std::cout << "Game Over! Final Score: " << score_ << std::endl;
}