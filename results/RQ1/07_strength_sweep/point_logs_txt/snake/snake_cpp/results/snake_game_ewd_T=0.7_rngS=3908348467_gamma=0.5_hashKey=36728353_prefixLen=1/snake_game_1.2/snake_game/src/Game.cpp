#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(), food_(), map_(20, 20), rules_() {}

void Game::run() {
    // Initialize game state
    snake_.setPosition({10, 10});  // Start snake in the middle
    food_.generate(map_);          // Generate initial food
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.getBody();  // This would normally be used to draw the snake
        food_.getPosition();  // This would normally be used to draw the food
        
        // Process user input (simplified for this example)
        // In a real implementation, this would read keyboard input
        std::cout << "Use WASD to control snake, Q to quit\n";
        
        // Move snake
        snake_.move(Direction::RIGHT);  // Simplified - in practice this would be based on user input
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary.\n";
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_);
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
}