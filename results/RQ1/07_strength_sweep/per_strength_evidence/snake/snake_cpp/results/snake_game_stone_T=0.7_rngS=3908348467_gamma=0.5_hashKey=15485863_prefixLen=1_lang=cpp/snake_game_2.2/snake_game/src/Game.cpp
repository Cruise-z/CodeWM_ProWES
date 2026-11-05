#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(std::make_unique<Snake>()),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>()),
      rules_(std::make_unique<Rules>()) {
    // Initialize game components
    food_->Generate();
}

void Game::run() {
    // Main game loop
    while (true) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_->Draw();
        snake_->Move();
        
        // Check for collisions
        if (rules_->CheckCollision(*snake_, *map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_->CheckFoodConsumption(*snake_, *food_)) {
            snake_->Grow();
            food_->Generate();
        }
        
        // Update game state
        rules_->UpdateGameState(*snake_, *food_, *map_);
        
        // Small delay to control game speed
        usleep(500000); // 0.5 seconds
    }
}