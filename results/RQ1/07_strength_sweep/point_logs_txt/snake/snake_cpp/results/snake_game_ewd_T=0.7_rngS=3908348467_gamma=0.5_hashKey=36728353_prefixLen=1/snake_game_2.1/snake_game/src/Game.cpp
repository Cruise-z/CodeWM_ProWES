#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(Position(10, 10))
    , food_()
    , map_(20, 20)
    , rules_() {
    // Initialize food at a random position
    food_.generate(snake_, map_);
}

void Game::run() {
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw(snake_, food_);
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Check if food was consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(snake_, map_);
        }
        
        // Move the snake (in a real game, this would be driven by user input)
        // For now, we'll just move it in a fixed pattern for demonstration
        static int move_count = 0;
        Direction dir = static_cast<Direction>(move_count % 4);
        snake_.move(dir);
        move_count++;
        
        // Small delay to make the game visible
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}