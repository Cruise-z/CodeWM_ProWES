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
      game_running_(true) {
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
 * This method controls the flow of the game, calling
 * necessary updates and rendering methods.
 */
void Game::run() {
    // Initialize game state
    food_->generate(5, 5);  // Place initial food
    
    while (game_running_) {
        // Clear screen (platform specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_->draw();
        snake_->move(1, 0);  // Move snake right for demo purposes
        food_->draw();       // Draw food
        
        // Check for collisions
        if (rules_->checkCollision(*snake_, *map_)) {
            game_running_ = false;
            std::cout << "Game Over! Snake hit the boundary." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_->checkFoodConsumption(*snake_, *food_)) {
            snake_->grow();
            food_->consume();
            // Generate new food at random position
            food_->generate(10, 10);  // Simplified for demo
        }
        
        // Update game state
        game_running_ = rules_->updateGameState(*snake_, *food_, *map_);
        
        // Small delay for demonstration
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}