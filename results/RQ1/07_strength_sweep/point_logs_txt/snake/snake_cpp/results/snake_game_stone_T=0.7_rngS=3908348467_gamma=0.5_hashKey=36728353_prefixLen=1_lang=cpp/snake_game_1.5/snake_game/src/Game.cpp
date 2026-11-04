#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {
}

Game::~Game() = default;

void Game::run() {
    // Initialize game state
    food_.generate(map_.getWidth(), map_.getHeight());
    
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw game elements
        map_.draw();
        snake_.getBody(); // This might be used for drawing
        food_.getPosition(); // This might be used for drawing
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            game_running = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Move snake (for demo purposes, we'll move it up)
        snake_.move(Direction::UP);
        
        // Simple delay to slow down the game
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
    
    std::cout << "Game Over!" << std::endl;
}