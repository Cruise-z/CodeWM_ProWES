#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {}

void Game::run() {
    // Initialize game state
    Position initial_food_pos = food_.Generate();
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.Draw();
        
        // Move the snake
        snake_.Move(Direction::RIGHT); // Default direction, in a real game this would be controlled by input
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, initial_food_pos)) {
            snake_.Grow();
            initial_food_pos = food_.Generate(); // Generate new food
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        #include <chrono>
        #include <thread>
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}