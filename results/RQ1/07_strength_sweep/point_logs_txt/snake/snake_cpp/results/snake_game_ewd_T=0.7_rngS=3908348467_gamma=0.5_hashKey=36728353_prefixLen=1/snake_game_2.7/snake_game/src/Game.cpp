#include "Game.h"
#include <iostream>
#include <thread>
#include <chrono>

Game::Game()
    : snake_(map_),
      food_(map_),
      rules_(map_) {
    // Initialize food on game start
    food_.generate();
}

void Game::run() {
    bool game_over = false;
    
    while (!game_over) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw(snake_, food_);
        
        // Check for collisions
        if (rules_.checkCollision(snake_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.generate(snake_.getSegments());
        }
        
        // Move the snake
        snake_.move(Direction::RIGHT);  // Default movement, can be changed with input
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game Over!" << std::endl;
}