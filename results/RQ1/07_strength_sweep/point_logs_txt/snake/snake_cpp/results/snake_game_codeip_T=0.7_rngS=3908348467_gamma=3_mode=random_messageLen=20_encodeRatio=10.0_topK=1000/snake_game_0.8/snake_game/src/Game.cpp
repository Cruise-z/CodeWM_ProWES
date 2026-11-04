#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(10, 10),  // Default map size
      rules_() {
}

void Game::run() {
    // Initialize game state
    snake_.setPosition({5, 5});  // Start snake in the middle of the map
    food_.generate({7, 7});      // Place initial food
    
    // Main game loop
    while (true) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        snake_.draw();
        food_.draw();
        
        // Process user input (simplified for this example)
        // In a real implementation, you would handle keyboard input here
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            // Generate new food at random position
            // In a real implementation, you'd want to avoid placing food on snake
            food_.generate({3, 3});
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        // In a real implementation, you might use a proper timer
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}