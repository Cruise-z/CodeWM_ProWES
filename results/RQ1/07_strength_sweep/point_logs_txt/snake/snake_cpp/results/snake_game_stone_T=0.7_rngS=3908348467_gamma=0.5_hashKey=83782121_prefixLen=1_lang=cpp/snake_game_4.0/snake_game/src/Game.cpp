#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()),
      is_running_(true) {
}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the overall game flow, calling
 * necessary updates and rendering functions.
 */
void Game::run() {
    // Initialize game state
    food_->generate(5, 5);  // Place initial food
    
    while (is_running_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game map
        map_->draw();
        
        // Draw the snake and food (simplified representation)
        std::cout << "Snake at (" << snake_->getX() << ", " << snake_->getY() << ")" << std::endl;
        std::cout << "Food at (" << food_->getX() << ", " << food_->getY() << ")" << std::endl;
        
        // Process game rules
        is_running_ = rules_->updateGameState(*snake_, *food_, *map_);
        
        // Simple movement for demo purposes
        snake_->move(1, 0);  // Move right for demo
        
        // Pause for demonstration
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}