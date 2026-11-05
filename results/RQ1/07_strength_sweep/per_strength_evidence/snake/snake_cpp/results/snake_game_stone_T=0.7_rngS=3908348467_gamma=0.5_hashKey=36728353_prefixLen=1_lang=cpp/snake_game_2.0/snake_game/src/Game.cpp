#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size 20x20
      rules_() {
}

void Game::run() {
    // Initialize game state
    snake_.setPosition({10, 10});  // Start snake in center
    
    // Generate initial food
    food_.generate(map_);
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw game elements
        map_.draw();
        snake_.getBody();  // This would typically trigger drawing
        food_.getPosition();  // This would typically trigger drawing
        
        // Process user input (simplified for this example)
        // In a real implementation, this would read actual keyboard input
        
        // Move snake
        snake_.move(Direction::RIGHT);  // Simplified movement
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_.getPosition())) {
            snake_.grow();
            food_.generate(map_);  // Generate new food
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this might use a timer or sleep function
        // For now, we'll just continue the loop
    }
}