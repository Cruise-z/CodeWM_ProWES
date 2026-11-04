#include "Game.h"
#include <iostream>
#include <thread>
#include <chrono>

Game::Game()
    : snake_({5, 5}, 3),  // Start snake at center with length 3
      food_({10, 10}),     // Initial food position
      map_(20, 20),        // 20x20 game map
      rules_() {
}

void Game::run() {
    std::cout << "Starting Snake Game...\n";
    std::cout << "Use WASD keys to control the snake. Press 'q' to quit.\n";
    
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        snake_.draw();
        food_.draw();
        
        // Display score (length of snake)
        std::cout << "Score: " << snake_.getLength() << "\n";
        
        // Simple input handling (in a real implementation, this would be more robust)
        char input;
        std::cout << "Enter direction (w/a/s/d) or q to quit: ";
        std::cin >> input;
        
        if (input == 'q') {
            break;
        }
        
        // Update snake direction based on input
        switch (input) {
            case 'w': snake_.move(Direction::UP); break;
            case 's': snake_.move(Direction::DOWN); break;
            case 'a': snake_.move(Direction::LEFT); break;
            case 'd': snake_.move(Direction::RIGHT); break;
            default: break;
        }
        
        // Check game rules
        rules_.updateGameState(snake_, food_, map_);
        
        // Check for collisions
        if (rules_.checkBoundaryCollision(snake_, map_) || 
            rules_.checkSelfCollision(snake_)) {
            std::cout << "Game Over!\n";
            break;
        }
        
        // Check if food was consumed
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.generate(map_);
        }
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}